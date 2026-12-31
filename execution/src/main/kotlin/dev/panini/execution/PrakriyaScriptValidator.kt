package dev.panini.execution

import dev.panini.vyakaranam.ast.grammaticalInvocations
import dev.panini.vyakaranam.ast.Pipeline
import dev.panini.core.Vibhakti
import dev.panini.sankhya.CanonicalNumeralStem
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.MulaPratipadikaIdentity
import dev.panini.vyakaranam.ast.ParyantaRangePada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.DocumentSourceSpan
import dev.panini.vyakaranam.ast.ProgramDocument
import dev.panini.vyakaranam.ast.SemanticDiagnostic
import dev.panini.vyakaranam.ast.SourceCorrection
import dev.panini.vyakaranam.parser.PaniniSemanticException

enum class PrakriyaDiagnosticSeverity { ERROR, WARNING }

data class PrakriyaDiagnostic(
    val offset: Int,
    val length: Int,
    override val message: String,
    val severity: PrakriyaDiagnosticSeverity = PrakriyaDiagnosticSeverity.ERROR,
    val replacement: String? = null,
    override val code: String = "VALIDATION",
    override val offendingText: String = "",
    override val corrections: List<SourceCorrection> = emptyList(),
    val missingParameters: List<PrakriyaParameter> = emptyList(),
) : SemanticDiagnostic<String> {
    override val span: DocumentSourceSpan = DocumentSourceSpan(offset, offset + length)
}

/** Performs declaration and call checks without executing the script. */
object PrakriyaScriptValidator {
    /**
     * A one-word compound number (एकादशन्) is an error; its fix is the segmented spelling (एक + दशन्).
     * Candidates are the parsed prātipadikas of the document, located by their AST source spans.
     */
    private fun segmentedNumeralSuggestions(source: String): List<PrakriyaDiagnostic> {
        val document = runCatching { dev.panini.vyakaranam.parser.PaniniParser().parseDocument(source) }
            .getOrNull() ?: return emptyList()
        val programs = document.items.flatMap { item ->
            when (item) {
                is dev.panini.vyakaranam.ast.Ukti -> listOf(item.body)
                is dev.panini.vyakaranam.ast.Prakriya -> item.body
                else -> emptyList()
            }
        }
        val padas = programs.flatMap { it.grammaticalInvocations() }.flatMap { it.vakya.padas }.flatMap { pada ->
            when (pada) {
                is dev.panini.vyakaranam.ast.SubantaPada -> listOf(pada)
                is dev.panini.vyakaranam.ast.SamuccitaSubanta -> pada.members.filterIsInstance<dev.panini.vyakaranam.ast.SubantaPada>()
                else -> emptyList()
            }
        }
        return padas.mapNotNull { pada ->
            val stem = pada.pratipadika as? dev.panini.vyakaranam.ast.MulaPratipadika ?: return@mapNotNull null
            if (stem.vikaras.isNotEmpty()) return@mapNotNull null
            val segmented = dev.panini.sankhya.DerivedCompoundCardinal.segmented(stem.text) ?: return@mapNotNull null
            val span = pada.sourceSpan ?: return@mapNotNull null
            PrakriyaDiagnostic(
                offset = span.start,
                length = stem.text.length,
                message = "Write the compound number segmented: '$segmented'.",
                severity = PrakriyaDiagnosticSeverity.ERROR,
                replacement = segmented,
                code = "SEGMENTED_NUMERAL",
                offendingText = stem.text,
            )
        }.distinctBy { it.offset }
    }

    /**
     * A compound cardinal's number is known only once it is evaluated, so the interpreter checks it at run
     * time. The editor evaluates each numeral pada the same way, through the binder, and reports the same
     * located NUMERAL_NUMBER_AGREEMENT with its fix before the script runs.
     */
    private fun numeralAgreementDiagnostics(source: String): List<PrakriyaDiagnostic> {
        val document = runCatching { dev.panini.vyakaranam.parser.PaniniParser().parseDocument(source) }
            .getOrNull() ?: return emptyList()
        val programs = document.items.flatMap { item ->
            when (item) {
                is dev.panini.vyakaranam.ast.Ukti -> listOf(item.body)
                is dev.panini.vyakaranam.ast.Prakriya -> item.body
                else -> emptyList()
            }
        }
        val padas = programs.flatMap { it.grammaticalInvocations() }.flatMap { it.vakya.padas }.flatMap { pada ->
            if (pada is dev.panini.vyakaranam.ast.SamuccitaSubanta) pada.members else listOf(pada)
        }
        return padas.mapNotNull { pada ->
            val error = try {
                dev.panini.execution.binding.NumeralPadaBinder.resolveSemanticValue(pada)
                null
            } catch (failure: PvmSemanticException) {
                failure.diagnostic
            } ?: return@mapNotNull null
            if (error.code != dev.panini.sankhya.SankhyaVacana.AGREEMENT_CODE) return@mapNotNull null
            val span = error.span ?: return@mapNotNull null
            PrakriyaDiagnostic(
                offset = span.start,
                length = span.endExclusive - span.start,
                message = error.message,
                severity = PrakriyaDiagnosticSeverity.ERROR,
                replacement = error.corrections.firstOrNull()?.replacement,
                code = error.code,
                offendingText = error.offendingText,
                corrections = error.corrections,
            )
        }.distinctBy { it.offset }
    }

    fun validate(source: String): List<PrakriyaDiagnostic> = validateWith(source, PvmScript::parse) +
        runCatching { SanadiVikaranaCheck.analyze(source, dev.panini.vyakaranam.parser.PaniniParser().parseDocument(source)) }.getOrDefault(emptyList())

    /** Validate an already parsed canonical document without reparsing editor text. */
    fun validate(source: String, document: ProgramDocument): List<PrakriyaDiagnostic> =
        validateWith(source) { PvmScript.fromDocument(document) } + SanadiVikaranaCheck.analyze(source, document)

    private fun validateWith(source: String, parseSource: (String) -> List<PvmScriptStatement>): List<PrakriyaDiagnostic> {
        val diagnostics = CanonicalNumeralStem.suggestions(source).mapTo(mutableListOf()) { suggestion ->
            PrakriyaDiagnostic(
                offset = suggestion.offset,
                length = suggestion.surface.length,
                message = "Use canonical numeral stem '${suggestion.canonical}' before a segmented suffix.",
                severity = PrakriyaDiagnosticSeverity.ERROR,
                replacement = suggestion.canonical,
                code = "SEGMENTED_NUMERAL",
                offendingText = suggestion.surface,
            )
        }
        segmentedNumeralSuggestions(source).forEach { diagnostics += it }
        numeralAgreementDiagnostics(source).forEach { diagnostics += it }
        DirectResultAssignment.suggestions(source).forEach { suggestion ->
            diagnostics += PrakriyaDiagnostic(
                offset = suggestion.offset,
                length = suggestion.length,
                message = "The preceding ततः result can be assigned directly without an explicit फल lookup.",
                severity = PrakriyaDiagnosticSeverity.WARNING,
                replacement = suggestion.replacement,
            )
        }
        val statements = runCatching { parseSource(source) }.getOrElse { error ->
            val semantic = (error as? PaniniSemanticException)?.diagnostic
            val executionSemantic = (error as? PvmSemanticException)?.diagnostic
            // Each number not written by its upadeśa is already named above, with its correction.
            if (semantic?.code == dev.panini.vyakaranam.parser.PaniniSemanticDiagnosticCode.SEGMENTED_NUMERAL && diagnostics.any { it.offset == semantic.span?.start }) return diagnostics
            diagnostics += PrakriyaDiagnostic(
                offset = semantic?.span?.start ?: executionSemantic?.span?.start ?: 0,
                length = semantic?.span?.let { it.endExclusive - it.start }
                    ?: executionSemantic?.span?.let { it.endExclusive - it.start }
                    ?: source.length.coerceAtLeast(1),
                message = "Source contains invalid Sanskrit: ${error.message.orEmpty()}",
                code = semantic?.code?.name ?: executionSemantic?.code ?: "INVALID_SOURCE",
                offendingText = semantic?.offendingText ?: executionSemantic?.offendingText.orEmpty(),
                corrections = semantic?.corrections?.takeIf { it.isNotEmpty() } ?: executionSemantic?.corrections.orEmpty(),
            )
            return diagnostics
        }
        diagnostics += UnreachableStatements.analyze(source, statements)
        diagnostics += MissingResults.analyze(source, statements)
        diagnostics += RepeatedConditions.analyze(source, statements)
        diagnostics += EarlyReads.analyze(source, statements)
        diagnostics += StrayTada.analyze(source, statements)
        diagnostics += RetiredLoopExits.analyze(statements)
        diagnostics += OlderKeptResults.analyze(source)
        diagnostics += OlderPurvaparaOrders.analyze(source)
        diagnostics += UndoneIntents.analyze(source, statements)
        diagnostics += OlderFrames.analyze(source, statements)
        diagnostics += UntaughtAffixes.analyze(source, statements)
        diagnostics += OpenRoles.analyze(source, statements)
        diagnostics += UnchangingLoops.analyze(source, statements)
        diagnostics += runCatching { Deferral.unread(PvmScript.parseWritten(source)) }.getOrDefault(emptyList()).map { unread ->
            val offset = source.indexOf(unread.text.trim()).coerceAtLeast(0)
            PrakriyaDiagnostic(offset, unread.text.trim().length.coerceAtMost(source.length - offset),
                "करणीयम् इदं कदापि न पठ्यते। (No later sentence names the place this deferred value fills, so it never runs.)",
                severity = PrakriyaDiagnosticSeverity.WARNING, code = Deferral.UNREAD, offendingText = unread.text.trim())
        }
        diagnostics += ResultTypes.analyze(source, statements)
        val registry = PrakriyaRegistry()

        legacySamjnaMarkers(source, statements).forEach { legacy ->
            diagnostics += PrakriyaDiagnostic(
                offset = legacy.first,
                length = legacy.last - legacy.first + 1,
                message = "संज्ञा denotes a grammatical technical term; declare reusable code with 'इति प्रक्रिया अस्ति'.",
                replacement = "इति प्रक्रिया + सुँ असँ + लट् + तिप्",
            )
        }

        statements.filterIsInstance<PvmScriptStatement.Sentence>().forEach { sentence ->
            val declaration = sentence.ukti?.let(ItiDeclarationAnalyzer::analyze) ?: return@forEach
            val marker = declaration.nominativeMarker ?: return@forEach
            if ((marker.pratipadika as? MulaPratipadika)?.lexicalIdentity == MulaPratipadikaIdentity.SIMA &&
                declaration.declaredPadas.none { it is ParyantaRangePada }
            ) {
                diagnostics += diagnostic(
                    source,
                    "सीमा",
                    "A सीमा requires an ablative lower bound and a segmented पर्यन्त upper boundary.",
                )
            }
        }

        statements.filterIsInstance<PvmScriptStatement.Sentence>().forEach { sentence ->
            try {
                TaddhitaStructEngine.detectResultSchema(sentence.text, sentence.ukti)?.let(registry::registerSchema)
            } catch (failure: IllegalArgumentException) {
                diagnostics += failure.semanticDiagnostic?.let { diagnostic(source, sentence.text, it.message).copy(code = it.code, offendingText = it.offendingText) }
                    ?: diagnostic(source, sentence.text, failure.message ?: "Invalid schema declaration.")
            }
        }

        statements.filterIsInstance<PvmScriptStatement.PrakriyaDefinition>().forEach { definition ->
            val parameters = definition.body.mapNotNull(PrakriyaSignatureDeclarationParser::parameter)
            parameters.groupBy(PrakriyaParameter::nameStem).filterValues { it.size > 1 }.keys.forEach { name ->
                diagnostics += diagnostic(source, name, "The parameter '$name' is declared more than once.")
            }
            parameters.mapNotNull(PrakriyaParameter::schema).filter { registry.resolveSchema(it) == null }.forEach { schema ->
                diagnostics += diagnostic(source, schema, PrakriyaDiagnostics.unknownSchema(schema))
                    .copy(code = PrakriyaDiagnostics.UNKNOWN_SCHEMA, offendingText = schema)
            }
            val results = definition.body.mapNotNull(PrakriyaSignatureDeclarationParser::result)
            if (results.size > 1) {
                diagnostics += diagnostic(source, "परिणाम", "A प्रक्रिया may declare only one result.")
            }
            results.singleOrNull()?.schema?.let { schema ->
                if (registry.resolveSchema(schema) == null) {
                    diagnostics += diagnostic(source, schema, "No परिणाम schema named '$schema' is declared.")
                }
            }
            // Do not derive call contracts from a contradictory declaration.
            if (parameters.map { it.nameStem }.distinct().size != parameters.size || results.size > 1) {
                return@forEach
            }
            val signature = runCatching { PrakriyaSignatureCompiler.compile(definition.body,
                definition.prakriya.declaredResult, definition.prakriya.resultPredicate) }.getOrElse { error ->
                diagnostics += (error as? IllegalArgumentException)?.semanticDiagnostic?.let { diagnostic(source, definition.nameSegmented, it.message).copy(code = it.code, offendingText = it.offendingText) } ?: diagnostic(source, definition.nameSegmented, error.message ?: "Invalid procedure signature.")
                return@forEach
            }
            val kriya = Prakriya(
                nameSegmented = definition.nameSegmented,
                nameStem = definition.prakriya.nameIdentity,
                body = definition.body,
                domainStem = definition.domainStem,
                visibility = definition.prakriya.modifiers.visibility,
                precedence = definition.prakriya.modifiers.precedence,
                signatureOverride = signature,
            )
            registry.register(kriya)
        }

        statements.filterIsInstance<PvmScriptStatement.Sentence>().forEach { sentence ->
            val pipeline = sentence.program as? Pipeline
            if (pipeline != null) {
                validatePipeline(source, pipeline, registry, diagnostics)
            } else {
                sentence.ukti?.let { registry.detectInvocation(it, staticAnalysis = true) }?.let { invocation ->
                    validateCall(source, invocation, diagnostics,
                        registry.all().mapTo(mutableSetOf()) { it.nameStem })
                }
            }
        }
        return diagnostics.distinct()
    }

    private fun validatePipeline(
        source: String,
        pipeline: Pipeline,
        registry: PrakriyaRegistry,
        diagnostics: MutableList<PrakriyaDiagnostic>,
    ) {
        val originalArguments = pipeline.arguments.mapIndexed { index, term ->
            PrakriyaArgument(
                term = term,
                pada = pipeline.argumentPadas.getOrNull(index),
                origin = PrakriyaArgumentOrigin.WRITTEN,
            )
        }
        var arguments = originalArguments
        var precedingType: PrakriyaValueType? = null
        val originalTypes = originalArguments.map { argument ->
            argument.pada?.let(PrakriyaValueClassifier::classifyStaticPada) ?: PrakriyaValueType.UNCONSTRAINED
        }
        var argumentTypes = originalTypes
        pipeline.stages.forEach { stage ->
            val invocation = try { registry.resolveStructuredInvocation(
                stage.operationStem,
                stage.domainStem,
                arguments,
                pipeline.sourceText,
                analyzedArgumentTypes = argumentTypes,
            ) } catch (failure: IllegalArgumentException) {
                diagnostics += diagnostic(source, stage.operationStem,
                    PipelineSemanticDiagnostics.atPipeline(
                        pipeline,
                        "INVALID_PIPELINE_TYPE_EVIDENCE",
                        failure.message ?: "Invalid pipeline type evidence.",
                    ))
                return
            } ?: return@forEach
            invocation.resolutionError?.let { message ->
                diagnostics += diagnostic(source, stage.operationStem,
                    PipelineSemanticDiagnostics.atPipeline(
                        pipeline, "AMBIGUOUS_PIPELINE_STAGE", message))
                return
            }
            val signature = invocation.kriya.signature
            if (signature.parameters.isNotEmpty()) {
                if (signature.parameters.size != arguments.size) {
                    diagnostics += diagnostic(source, stage.operationStem,
                        PipelineSemanticDiagnostics.atPipeline(
                            pipeline,
                            "PROCEDURE_ARITY_MISMATCH",
                            PrakriyaDiagnostics.arity(
                                stage.operationStem, signature.parameters.size, arguments.size),
                        ))
                } else {
                    if (signature.hasTypedParticipants && !TypedParticipantBinding.acceptsTypes(
                            signature.parameters.map { it.type }, argumentTypes)) {
                        diagnostics += diagnostic(source, stage.operationStem,
                            PipelineSemanticDiagnostics.atPipeline(
                                pipeline,
                                "PROCEDURE_PARTICIPANT_TYPE_MISMATCH",
                                "मानानां प्रकाराः न सङ्गच्छन्ते। (Procedure typed participant mismatch)",
                            ))
                    }
                    signature.parameters.zip(argumentTypes).takeUnless { signature.hasTypedParticipants }
                        .orEmpty().withIndex().firstOrNull { (_, pair) ->
                        val (parameter, actual) = pair
                        parameter.type != PrakriyaValueType.UNCONSTRAINED &&
                            actual != PrakriyaValueType.UNCONSTRAINED && parameter.type != actual
                    }?.let { mismatch ->
                        val (parameter, actual) = mismatch.value
                        diagnostics += diagnostic(source, stage.operationStem,
                            PipelineSemanticDiagnostics.atPipeline(
                                pipeline,
                                "PIPELINE_ARGUMENT_TYPE_MISMATCH",
                                "Pipeline type mismatch: ${parameter.type} cannot consume $actual for '${parameter.nameStem}'.",
                                mismatch.index,
                            ))
                    }
                }
            }
            precedingType = signature.resultType ?: signature.resultSchema?.let { PrakriyaValueType.RUPA }
            argumentTypes = listOf(precedingType ?: PrakriyaValueType.UNCONSTRAINED) + originalTypes.drop(1)
            arguments = listOf(
                PrakriyaArgument(
                    term = "फल",
                    origin = PrakriyaArgumentOrigin.PIPE,
                ),
            ) + originalArguments.drop(1)
        }
    }

    private fun validateCall(
        source: String,
        invocation: PrakriyaInvocation,
        diagnostics: MutableList<PrakriyaDiagnostic>,
        knownOperationStems: Set<String>,
    ) {
        invocation.resolutionError?.let { message ->
            diagnostics += diagnostic(source, invocation.kriya.nameStem,
                PrakriyaCallDiagnostics.atInvocation(
                    invocation, "AMBIGUOUS_PROCEDURE_OVERLOAD", message))
            return
        }
        val signature = invocation.kriya.signature
        val callName = invocation.kriya.nameStem
        val resolution = PrakriyaInvocationArgumentResolver.resolve(invocation, knownOperationStems)
        if (resolution is PrakriyaArgumentResolution.Failure) {
            val semantic = resolution.diagnostic
            diagnostics += semantic.span?.let { span ->
                PrakriyaDiagnostic(
                    offset = span.start,
                    length = (span.endExclusive - span.start).coerceAtLeast(1),
                    message = semantic.message,
                    code = semantic.code,
                    offendingText = semantic.offendingText,
                    missingParameters = semantic.missingParameters,
                )
            } ?: diagnostic(source, callName, semantic.message).copy(
                code = semantic.code,
                offendingText = semantic.offendingText,
                corrections = semantic.corrections,
                missingParameters = semantic.missingParameters,
            )
            return
        }
        if (signature.parameters.isEmpty()) return
        val arguments = (resolution as PrakriyaArgumentResolution.Success).arguments
        if (arguments.size != signature.parameters.size) {
            diagnostics += diagnostic(source, callName, PrakriyaCallDiagnostics.atInvocation(
                invocation,
                "PROCEDURE_ARITY_MISMATCH",
                PrakriyaDiagnostics.arity(callName, signature.parameters.size, arguments.size),
            ))
            return
        }
        if (signature.hasTypedParticipants) {
            val types = arguments.map { argument ->
                argument.argument.value?.let(PrakriyaValueClassifier::classifyValue)
                    ?: argument.argument.pada?.let(PrakriyaValueClassifier::classifyStaticPada)
                    ?: PrakriyaValueType.UNCONSTRAINED
            }
            if (!TypedParticipantBinding.acceptsTypes(signature.parameters.map { it.type }, types))
                diagnostics += diagnostic(source, callName, PrakriyaCallDiagnostics.atInvocation(
                    invocation,
                    "PROCEDURE_PARTICIPANT_TYPE_MISMATCH",
                    "मानानां प्रकाराः न सङ्गच्छन्ते। (Procedure typed participant mismatch)",
                ))
            return
        }
        signature.parameters.zip(arguments).withIndex().firstOrNull { (_, pair) ->
            val (parameter, argument) = pair
            val actual = argument.argument.value?.let(PrakriyaValueClassifier::classifyValue)
                ?: argument.argument.pada?.let(PrakriyaValueClassifier::classifyStaticPada)
                ?: PrakriyaValueType.UNCONSTRAINED
            parameter.type != PrakriyaValueType.UNCONSTRAINED &&
                actual != PrakriyaValueType.UNCONSTRAINED && parameter.type != actual
        }?.let { mismatch ->
            val parameter = mismatch.value.first
            diagnostics += diagnostic(source, callName, PrakriyaCallDiagnostics.atInvocation(
                invocation,
                "PROCEDURE_ARGUMENT_TYPE_MISMATCH",
                PrakriyaDiagnostics.parameterType(parameter),
                mismatch.index,
            ))
        }
    }

    private fun legacySamjnaMarkers(
        source: String,
        statements: List<PvmScriptStatement>,
    ): List<IntRange> {
        val legacyMarkers = statements
            .filterIsInstance<PvmScriptStatement.Sentence>()
            .mapNotNull { sentence ->
                val declaration = sentence.ukti?.let(ItiDeclarationAnalyzer::analyze) ?: return@mapNotNull null
                val marker = declaration.nominativeMarker ?: return@mapNotNull null
                if ((marker.pratipadika as? MulaPratipadika)?.lexicalIdentity != MulaPratipadikaIdentity.SAMJNA ||
                    !marker.sup.supports(Vibhakti.PRATHAMA)
                ) return@mapNotNull null
                "इति${marker.sourceText.filterNot(Char::isWhitespace)}"
            }
        if (legacyMarkers.isEmpty()) return emptyList()
        val sourceMap = SourceTextMap(source)
        var searchFrom = 0
        return legacyMarkers.mapNotNull { marker ->
            val located = sourceMap.locate(marker, searchFrom) ?: return@mapNotNull null
            searchFrom = located.nextCompactOffset
            located.span.start until located.span.endExclusive
        }
    }

    private fun diagnostic(source: String, token: String, message: String): PrakriyaDiagnostic {
        val offset = source.indexOf(token).coerceAtLeast(0)
        return PrakriyaDiagnostic(offset, token.length.coerceAtLeast(1), message)
    }

    private fun diagnostic(
        source: String,
        token: String,
        semantic: SemanticDiagnostic<String>,
    ): PrakriyaDiagnostic = semantic.span?.let { span ->
        PrakriyaDiagnostic(
            offset = span.start,
            length = (span.endExclusive - span.start).coerceAtLeast(1),
            message = semantic.message,
            code = semantic.code,
            offendingText = semantic.offendingText,
            corrections = semantic.corrections,
        )
    } ?: diagnostic(source, token, semantic.message).copy(
        code = semantic.code,
        offendingText = semantic.offendingText,
        corrections = semantic.corrections,
    )
}
