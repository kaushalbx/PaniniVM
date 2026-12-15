package dev.panini.execution

import dev.panini.core.Karaka
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.Ukti

/** Executes one invocation node or delegates a named reusable prakriyā call. */
internal class PvmInvocationExecutor(private val vm: PaniniVM) {
    data class Request(
        val node: Invocation,
        val sessionKey: String,
        val scope: ExecutionScope,
        val speaker: String,
        val listener: String,
        val registry: PrakriyaRegistry,
        val sourceFile: String?,
        val conditionEvaluation: Boolean,
        val persistSession: Boolean,
        val injectedKarman: InjectedKarmanBinding?,
        val onResult: ((ExecutionResult) -> Unit)?,
        val executePrakriya: (PrakriyaInvocation) -> List<ExecutionResult>,
    )

    fun execute(request: Request): List<ExecutionResult> {
        // An explicit फल already names the preceding result. It must not also
        // arrive as an injected operand, including after a conditional branch.
        val explicitResult = request.node.vakya.padas.any { pada ->
            when (pada) {
                is dev.panini.vyakaranam.ast.SubantaPada -> NaturalSemanticNormalizer.isPriorResult(pada)
                is dev.panini.vyakaranam.ast.SamuccitaSubanta -> pada.members.filterIsInstance<dev.panini.vyakaranam.ast.SubantaPada>().any(NaturalSemanticNormalizer::isPriorResult)
                else -> false
            }
        }
        val injectedKarman = request.injectedKarman.takeUnless {
            explicitResult || PriorResultInjection.hasExplicitDisplayObject(request.node) ||
                PriorResultInjection.priorClauseWritesObject(request.node)
        }
        val text = request.node.vakya.sourceText.trim().trimEnd('।', '॥').trim() + " ।"
        val parsedUkti = Ukti(sourceText = text, body = request.node)
        val invocation = try { request.registry.detectInvocation(
            parsedUkti,
            callerSourceFile = request.sourceFile,
            injectedKarman = injectedKarman,
            resolvePriorResult = {
                vm.runtimeValue(request.sessionKey, dev.panini.execution.binding.PhalaReference.RUNTIME_KEY)
                    ?: vm.kriyaMemory(request.sessionKey).latestKriya()?.phala
            },
            resolveValue = { name -> request.scope.environment.values[name]
                ?: vm.runtimeValue(request.sessionKey, name) },
            resolveActionResult = { reference ->
                val memory = vm.kriyaMemory(request.sessionKey)
                reference.select(memory)?.phala
            },
        ) } catch (failure: IllegalArgumentException) {
            return listOf(failure.toFailure("Invalid procedure invocation.", text))
        }
        if (invocation != null) {
            val references = invocation.arguments.mapNotNull { it.actionResult }
            dev.panini.execution.binding.NamedActionResultReferenceResolver
                .agreementDiagnostic(references)?.let { diagnostic ->
                    return listOf(ExecutionResult.Failure(
                        ExecutionError.INVALID_VALUE,
                        diagnostic.message,
                        diagnostic = ExecutionDiagnostic.from(diagnostic),
                    ))
                }
            val memory = vm.kriyaMemory(request.sessionKey)
            val arguments = invocation.arguments.map { argument ->
                val pada = argument.pada as? dev.panini.vyakaranam.ast.SubantaPada
                if (argument.actionResult == null && pada != null &&
                    NaturalSemanticNormalizer.isPriorResult(pada) && argument.value == null) {
                    return listOf(ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
                        "पूर्वं फलं नास्ति। (No preceding result is available for this फल procedure argument)"))
                }
                val reference = argument.actionResult ?: return@map argument
                val result = reference.select(memory)
                val value = result?.phala ?: return listOf(ExecutionResult.Failure(
                    ExecutionError.INVALID_VALUE, "तस्याः क्रियायाः फलं नास्ति। (No completed named action result is available for this procedure argument)",
                ))
                argument.copy(value = value)
            }
            return request.executePrakriya(invocation.copy(arguments = arguments, argumentValues = arguments.map { it.value }))
        }

        return listOf(
            vm.evalParsed(
                parsedUkti,
                request.sessionKey,
                request.scope,
                request.speaker,
                request.listener,
                evaluateCondition = request.conditionEvaluation,
                persistSession = request.persistSession,
                injectedBindings = injectedKarman?.let {
                    mapOf(Karaka.KARMAN to ExecutionExpression.Reference(it.reference))
                }.orEmpty(),
            ),
        ).also { produced -> produced.forEach { request.onResult?.invoke(it) } }
    }
}
