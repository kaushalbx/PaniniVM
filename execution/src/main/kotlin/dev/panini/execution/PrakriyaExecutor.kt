package dev.panini.execution

import dev.panini.execution.binding.FrequencyExtractor
import dev.panini.vyakaranam.ast.ProgramNode
import dev.panini.vyakaranam.ast.Repeat

/** Executes one reusable prakriyā independently of script control-flow orchestration. */
internal class PrakriyaExecutor {
    data class Request(
        val invocation: PrakriyaInvocation,
        val scope: ExecutionScope,
        val registry: PrakriyaRegistry,
        val callerSourceFile: String?,
        val resolveValue: (String) -> SanskritValue? = { null },
        val executeBody: (
            program: ProgramNode,
            scope: ExecutionScope,
            sourceFile: String?,
        ) -> List<ExecutionResult>,
    )

    fun execute(request: Request): List<ExecutionResult> {
        val invocation = request.invocation
        invocation.resolutionError?.let { message ->
            val diagnostic = PrakriyaCallDiagnostics.atInvocation(
                invocation, "AMBIGUOUS_PROCEDURE_OVERLOAD", message)
            return listOf(ExecutionResult.Failure(
                ExecutionError.AMBIGUOUS_OPERATION,
                diagnostic.message,
                diagnostic = ExecutionDiagnostic.from(diagnostic),
            ))
        }
        val bodyAnalysis = try { invocation.kriya.bodyAnalysis } catch (failure: IllegalArgumentException) {
            return listOf(failure.toFailure("Invalid procedure signature.", invocation.fullText))
        }
        val signature = bodyAnalysis.signature
        val argumentResolution = PrakriyaInvocationArgumentResolver.resolve(invocation,
            request.registry.all().mapTo(mutableSetOf()) { it.nameStem })
        if (argumentResolution is PrakriyaArgumentResolution.Failure) {
            return listOf(ExecutionResult.Failure(
                ExecutionError.INVALID_VALUE,
                argumentResolution.message,
                diagnostic = ExecutionDiagnostic.from(argumentResolution.diagnostic),
            ))
        }
        val resolvedArguments = (argumentResolution as PrakriyaArgumentResolution.Success).arguments
        val argTerms = argumentResolution.terms
        val callFrame = try { PrakriyaCallFrame.createResolved(
            invocation,
            resolvedArguments,
            request.scope,
            request.resolveValue,
            bodyAnalysis,
        ) } catch (failure: IllegalArgumentException) {
            return listOf(failure.toFailure("Invalid procedure inputs.", invocation.fullText))
        }

        validateArguments(request.registry, invocation, signature, argTerms, callFrame)?.let { return listOf(it) }
        validateGuards(invocation, argTerms, callFrame)?.let { return listOf(it) }

        val results = mutableListOf<ExecutionResult>()
        val repetitionCount = (invocation.ukti?.body as? Repeat)?.count
            ?: invocation.ukti?.grammaticalVakyas()?.firstOrNull()?.padas
                ?.let(FrequencyExtractor::extractAbhyasaCount)
            ?: 1
        val knownOperationStems = request.registry.all().mapTo(mutableSetOf()) { it.nameStem }
        val boundBodies = bodyAnalysis.executableBodies.map { program ->
            PrakriyaAstArgumentBinder.bind(
                program, signature.parameters, callFrame.arguments.size, knownOperationStems,
            )
        }
        repeat(repetitionCount) {
            // A सीमा declared in the body is this call's active range from that sentence on.
            var localScope = callFrame.localScope
            boundBodies.forEachIndexed { index, boundProgram ->
                RangeDeclarationReading.range(boundProgram)?.let { range ->
                    localScope = localScope.copy(environment = localScope.environment.with(ACTIVE_RANGE_NAME, range))
                    return@forEachIndexed
                }
                val sourceFile = invocation.kriya.sourceFile ?: request.callerSourceFile
                val produced = request.executeBody(boundProgram, localScope, sourceFile)
                val contract = ShouldStatement.contractCode(boundBodies, index)
                if (contract != null && produced.completion == Completion.FAILED) {
                    // A precondition blames the call; a postcondition, the procedure's own sentence.
                    val message = ShouldStatement.contractMessage(contract, boundProgram as dev.panini.vyakaranam.ast.Invocation)
                    val diagnostic = if (contract == ShouldStatement.PRECONDITION)
                        ExecutionDiagnostic.from(PrakriyaCallDiagnostics.atInvocation(invocation, contract, message))
                    else ExecutionDiagnostic(contract, message)
                    return results + CollectionDiagnostics.failure(diagnostic)
                }
                // A postcondition that holds leaves the procedure's result as it was.
                if (contract == ShouldStatement.POSTCONDITION) return@forEachIndexed
                results += produced
                when (produced.completion) {
                    Completion.NORMAL -> Unit
                    // Neither a failure nor a suspension is a completed result.
                    Completion.FAILED, Completion.SUSPENDED, Completion.HALTED -> return results
                    Completion.RETURNED -> {
                        validateResult(invocation, request.registry, results)?.let { results += it }
                        return results.map { if (it.completion == Completion.RETURNED)
                            (it as ExecutionResult.Success).copy(controlSignal = null) else it }
                    }
                    // तिष्ठ leaves the caller's loop; it must not bypass the result contract.
                    Completion.LEFT_LOOP -> {
                        validateResult(invocation, request.registry, results)?.let { results += it }
                        return results
                    }
                }
            }
        }

        validateResult(invocation, request.registry, results)?.let { results += it }
        return results
    }

    private fun validateArguments(
        registry: PrakriyaRegistry,
        invocation: PrakriyaInvocation,
        signature: PrakriyaSignature,
        terms: List<String>,
        frame: PrakriyaCallFrame,
    ): ExecutionResult.Failure? {
        if (signature.parameters.isNotEmpty() && signature.parameters.size != terms.size) {
            val diagnostic = PrakriyaCallDiagnostics.atInvocation(
                invocation,
                "PROCEDURE_ARITY_MISMATCH",
                PrakriyaDiagnostics.arity(invocation.kriya.nameStem, signature.parameters.size, terms.size),
            )
            return ExecutionResult.Failure(
                ExecutionError.INVALID_VALUE,
                diagnostic.message,
                diagnostic = ExecutionDiagnostic.from(diagnostic),
            )
        }
        val mismatch = signature.parameters.zip(terms).withIndex().firstOrNull { (index, pair) ->
            val value = frame.arguments.getOrNull(index)
            val schema = pair.first.schema
            if (value != null && schema != null) {
                val declared = registry.resolveSchema(schema) ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
                    PrakriyaDiagnostics.unknownSchema(schema),
                    diagnostic = ExecutionDiagnostic(PrakriyaDiagnostics.UNKNOWN_SCHEMA, PrakriyaDiagnostics.unknownSchema(schema)))
                !PrakriyaValueClassifier.fitsSchema(value, schema, declared.fields)
            } else if (value != null) !PrakriyaValueClassifier.accepts(pair.first.type, value)
            else pair.first.type != PrakriyaValueType.UNCONSTRAINED &&
                PrakriyaValueClassifier.classifyTerm(pair.second) != pair.first.type
        } ?: return null
        val diagnostic = PrakriyaCallDiagnostics.atInvocation(
            invocation,
            "PROCEDURE_ARGUMENT_TYPE_MISMATCH",
            PrakriyaDiagnostics.parameterType(mismatch.value.first),
            mismatch.index,
        )
        return ExecutionResult.Failure(
            ExecutionError.INVALID_VALUE,
            diagnostic.message,
            diagnostic = ExecutionDiagnostic.from(diagnostic),
        )
    }

    private fun validateGuards(
        invocation: PrakriyaInvocation,
        terms: List<String>,
        frame: PrakriyaCallFrame,
    ): ExecutionResult.Failure? {
        invocation.kriya.nishedhaGuards.forEach { guard ->
            if (NishedhaGuardEvaluator.numericProhibition(guard,
                    invocation.kriya.signature.parameters, frame.arguments.size) == null &&
                PrakriyaSignatureCompiler.inferGuardType(guard) == null) {
                val diagnostic = PrakriyaCallDiagnostics.atInvocation(
                    invocation,
                    "UNSUPPORTED_PROCEDURE_PROHIBITION",
                    "Unsupported procedure prohibition: '${guard.text.trim()}'",
                )
                return ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
                    diagnostic.message, diagnostic = ExecutionDiagnostic.from(diagnostic))
            }
            val requiredType = invocation.kriya.signature.argumentType
            if (NishedhaGuardEvaluator.isProhibited(
                    guard,
                    invocation.kriya.signature.parameters,
                    frame.arguments,
                ) || requiredType != null && frame.arguments.any {
                    !PrakriyaValueClassifier.accepts(requiredType, it)
                }
            ) {
                val diagnostic = PrakriyaCallDiagnostics.atInvocation(
                    invocation,
                    "PROCEDURE_PROHIBITION_TRIGGERED",
                    "निषेध-प्रतिषेधः: Prohibition triggered by '${guard.text.trim()}'",
                )
                return ExecutionResult.Failure(
                    ExecutionError.ACTION_FAILED,
                    diagnostic.message,
                    diagnostic = ExecutionDiagnostic.from(diagnostic),
                )
            }
        }
        return null
    }

    private fun validateResult(
        invocation: PrakriyaInvocation,
        registry: PrakriyaRegistry,
        results: List<ExecutionResult>,
    ): ExecutionResult.Failure? {
        val signature = invocation.kriya.signature
        if ((signature.resultType != null || signature.resultSchema != null) && results.isEmpty()) {
            return ExecutionResult.Failure(
                ExecutionError.INVALID_VALUE,
                "प्रक्रिया-परिणामः: '${invocation.kriya.nameStem}' declared a result but produced none.",
            )
        }
        signature.resultType?.let { expected ->
            val finalResult = results.lastOrNull() as? ExecutionResult.Success ?: return null
            val value = finalResult.typedValue ?: SanskritValue.of(finalResult.value)
            val actual = PrakriyaValueClassifier.classifyValue(value)
            if (!PrakriyaValueClassifier.accepts(expected, value)) {
                return ExecutionResult.Failure(
                    ExecutionError.INVALID_VALUE,
                    "प्रक्रिया-परिणामप्रकारः: '${invocation.kriya.nameStem}' declared $expected but returned $actual.",
                )
            }
        }
        signature.resultSchema?.let { expected ->
            val schema = registry.resolveSchema(expected) ?: return ExecutionResult.Failure(
                ExecutionError.INVALID_VALUE,
                "प्रक्रिया-परिणामरूपम्: No schema named '$expected' is declared.",
            )
            val finalResult = results.lastOrNull() as? ExecutionResult.Success ?: return null
            val structured = finalResult.typedValue as? SanskritValue.Rupa
                ?: return ExecutionResult.Failure(
                    ExecutionError.INVALID_VALUE,
                    "प्रक्रिया-परिणामरूपम्: '${invocation.kriya.nameStem}' must return '$expected'.",
                )
            if (structured.schema != expected || structured.fields.keys != schema.fields.toSet()) {
                return ExecutionResult.Failure(
                    ExecutionError.INVALID_VALUE,
                    "प्रक्रिया-परिणामरूपम्: '$expected' requires ${schema.fields}, but returned ${structured.fields.keys}.",
                )
            }
        }
        return null
    }
}
