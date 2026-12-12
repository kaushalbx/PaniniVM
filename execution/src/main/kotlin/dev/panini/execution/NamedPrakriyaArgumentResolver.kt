package dev.panini.execution

import dev.panini.core.Vibhakti
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.DocumentSourceSpan
import dev.panini.vyakaranam.ast.SemanticDiagnostic
import dev.panini.vyakaranam.ast.SourceLocatedNode
import dev.panini.execution.binding.PhalaReference
import dev.panini.execution.binding.referenceKey

sealed interface PrakriyaArgumentResolution {
    data class Success(
        val arguments: List<ResolvedPrakriyaArgument>,
        val named: Boolean,
    ) : PrakriyaArgumentResolution {
        val terms: List<String> get() = arguments.map { it.argument.term }

        companion object {
            fun fromPadas(padas: List<SubantaPada>): Success = Success(
                padas.map { pada ->
                    ResolvedPrakriyaArgument(
                        parameter = null,
                        argument = PrakriyaArgument(
                            term = pada.pratipadika.referenceKey(),
                            pada = pada,
                            origin = PrakriyaArgumentOrigin.WRITTEN,
                        ),
                        bindingKind = PrakriyaArgumentBindingKind.POSITIONAL,
                    )
                },
                named = false,
            )
        }
    }
    data class Failure(val diagnostic: PrakriyaArgumentDiagnostic) : PrakriyaArgumentResolution {
        constructor(message: String) : this(PrakriyaArgumentDiagnostic("INVALID_ARGUMENT_MORPHOLOGY", message))
        val message: String get() = diagnostic.message
    }
}

/** A grammatical call-argument failure retained across validation, interpretation, and compilation. */
data class PrakriyaArgumentDiagnostic(
    override val code: String,
    override val message: String,
    override val span: DocumentSourceSpan? = null,
    override val offendingText: String = "",
    /** Canonical declaration slots absent from a named call; values are intentionally not invented. */
    val missingParameters: List<PrakriyaParameter> = emptyList(),
) : SemanticDiagnostic<String>

enum class PrakriyaArgumentBindingKind { POSITIONAL, NAMED, PIPE, DEFAULT }

/** A call operand after grammatical resolution, retaining its declared role and source AST/value. */
data class ResolvedPrakriyaArgument(
    val parameter: PrakriyaParameter?,
    val argument: PrakriyaArgument,
    val bindingKind: PrakriyaArgumentBindingKind,
    /** Written सप्तमी/षष्ठी slot label for a named binding, retained for IDE/source tooling. */
    val parameterPada: SubantaPada? = null,
) {
    companion object {
        /** The value a declaration gives an input its call leaves unsaid. */
        fun default(parameter: PrakriyaParameter): ResolvedPrakriyaArgument {
            val value = requireNotNull(parameter.default)
            return ResolvedPrakriyaArgument(parameter, PrakriyaArgument(value.toDisplayText(), value = value,
                origin = PrakriyaArgumentOrigin.WRITTEN), PrakriyaArgumentBindingKind.DEFAULT)
        }
    }

    /** Whether this operand is the grammatical discourse anaphor for the preceding result. */
    val isPriorResult: Boolean
        get() = when {
            argument.origin == PrakriyaArgumentOrigin.PIPE -> true
            argument.pada is SubantaPada -> NaturalSemanticNormalizer.isPriorResult(argument.pada)
            else -> PrakriyaInvocationMatcher.normalizeIdentity(argument.term) == PhalaReference.KEY
        }

    /** Canonical referent name, derived from the parsed nominal whenever available. */
    val referenceName: String
        get() = (argument.pada as? SubantaPada)
            ?.pratipadika
            ?.referenceKey()
            ?: PrakriyaInvocationMatcher.normalizeIdentity(argument.term)

    /** Shared compiler/interpreter view of this argument's value evidence. */
    fun semanticOperand(compatibilityValue: SanskritValue? = null): SemanticOperand {
        val constraint = parameter?.type?.takeUnless { it == PrakriyaValueType.UNCONSTRAINED }
        val analyzed = argument.pada?.let { SemanticOperandAnalysis.nominal(it, constraint) }
        if (analyzed is SemanticOperand.Literal) return analyzed
        val resolved = argument.value ?: compatibilityValue
        if (resolved != null) return SemanticOperand.Resolved(resolved, argument.pada, constraint)
        return analyzed ?: SemanticOperand.Reference(referenceName, typeConstraint = constraint)
    }
}

/** Binds natural सप्तमी parameter slots (and legacy षष्ठी labels) to द्वितीया values. */
object NamedPrakriyaArgumentResolver {
    private data class NamedValue(
        val name: String,
        val pada: SubantaPada,
        val parameterPada: SubantaPada,
    )

    /** Resolves argument order from the canonical AST without rendering and reparsing it. */
    fun resolve(padas: List<SubantaPada>, signature: PrakriyaSignature): PrakriyaArgumentResolution {
        val unsupported = padas.firstOrNull {
            !it.sup.supports(Vibhakti.DVITIYA) && !it.sup.supports(Vibhakti.SAPTAMI) &&
                !it.sup.supports(Vibhakti.SASTHI)
        }
        if (unsupported != null) return failure(
            code = "UNSUPPORTED_ARGUMENT_MORPHOLOGY",
            message = "मानस्य रूपम् अत्र न स्वीकृतम्। (Unsupported procedure argument morphology: '${unsupported.sourceText}')",
            padas = listOf(unsupported),
        )
        val positionalPadas = padas.filter { it.sup.supports(Vibhakti.DVITIYA) }
        return resolve(padas, signature, positionalPadas)
    }

    private fun resolve(
        padas: List<SubantaPada>,
        signature: PrakriyaSignature,
        positionalPadas: List<SubantaPada>,
    ): PrakriyaArgumentResolution {
        val slots = padas.filter { it.sup.supports(Vibhakti.SAPTAMI) || it.sup.supports(Vibhakti.SASTHI) }
        // A unique slot and unique value determine the relation without word order.
        // Several slot/value pairs still require explicit local attachment evidence.
        val uniqueValue = positionalPadas.singleOrNull().takeIf { slots.size == 1 }
        slots.firstOrNull { pada -> pada.sup.affixCandidates.none { it.vacana == dev.panini.core.Vacana.EKAVACANA } }?.let { pada ->
            return failure(
                code = "INVALID_PARAMETER_NUMBER",
                message = "मानपदम् एकवचने प्रयोज्यम्। (Parameter slot '${pada.stem()}' is singular; dual or plural slot references are unsupported)",
                padas = listOf(pada),
            )
        }
        // A value written directly after its slot is the explicit pairing. Nothing in the morphology links a
        // सप्तमी slot to a द्वितीया value, so a slot without one takes the single value left unpaired, wherever
        // it stands; with several left over, choosing by distance would be a guess.
        val adjacent = padas.withIndex().mapNotNull { (index, pada) ->
            if (slots.none { it === pada }) return@mapNotNull null
            val next = padas.getOrNull(index + 1)?.takeIf { next -> next.sup.supports(Vibhakti.DVITIYA) && slots.none { it === next } }
            next?.let { pada to it }
        }
        fun adjacentValue(slot: SubantaPada) = adjacent.firstOrNull { it.first === slot }?.second
        val unpairedValues = positionalPadas.filter { value -> adjacent.none { it.second === value } }
        val unpairedSlots = slots.filter { adjacentValue(it) == null }
        if (uniqueValue == null && unpairedSlots.size > 1 && unpairedValues.size > 1) {
            return failure(
                code = dev.panini.execution.binding.CaseFormConstruction.AMBIGUOUS_ATTACHMENT,
                message = "सम्बन्धसन्देहः: ${unpairedSlots.map { it.stem() }} इति मानस्थानानां मूल्यानि " +
                    "${unpairedValues.map { it.sourceText }} इत्येषु अनिश्चितानि।",
                padas = unpairedSlots + unpairedValues,
            )
        }
        val pairs = slots.map { pada ->
            val value = uniqueValue ?: adjacentValue(pada)
                ?: unpairedValues.singleOrNull()?.takeIf { unpairedSlots.size == 1 }
                ?: return failure(
                    code = "MISSING_NAMED_ARGUMENT_VALUE",
                    message = "कारकदोषः: '${pada.stem()}' इति मानस्थानस्य द्वितीयान्तं मूल्यम् अपेक्षितम्।",
                    padas = listOf(pada),
                )
            NamedValue(pada.stem(), value, pada)
        }
        if (pairs.isEmpty()) return PrakriyaArgumentResolution.Success.fromPadas(positionalPadas)
        if (pairs.size != positionalPadas.size) {
            return failure(
                code = "MIXED_ARGUMENT_BINDING",
                message = "मानदोषः: स्थाननिर्दिष्टानि क्रमानुसाराणि च मानानि एकत्र न योजनीयानि।",
                padas = padas,
            )
        }
        val duplicates = pairs.groupBy(NamedValue::name).filterValues { it.size > 1 }.keys
        if (duplicates.isNotEmpty()) {
            return failure("DUPLICATE_NAMED_ARGUMENT", "पुनरुक्तमानानि: $duplicates।", padas)
        }
        val supplied = pairs.associateBy(NamedValue::name)
        val expected = signature.parameters.map(PrakriyaParameter::nameStem)
        val unknown = supplied.keys - expected.toSet()
        if (unknown.isNotEmpty()) {
            return failure("UNKNOWN_NAMED_ARGUMENT", "अज्ञातमानानि: $unknown।", padas)
        }
        val missing = signature.parameters.filter { it.default == null }.map(PrakriyaParameter::nameStem).filterNot(supplied::containsKey)
        if (missing.isNotEmpty()) {
            return failure(
                "MISSING_NAMED_ARGUMENT",
                "लुप्तमानानि: $missing।",
                padas,
                missingParameters = signature.parameters.filter { it.nameStem in missing },
            )
        }
        return PrakriyaArgumentResolution.Success(
            signature.parameters.map { parameter ->
                val named = supplied[parameter.nameStem] ?: return@map ResolvedPrakriyaArgument.default(parameter)
                val value = named.pada
                ResolvedPrakriyaArgument(
                    parameter = parameter,
                    argument = PrakriyaArgument(
                        term = value.pratipadika.referenceKey(),
                        pada = value,
                        origin = PrakriyaArgumentOrigin.WRITTEN,
                    ),
                    bindingKind = PrakriyaArgumentBindingKind.NAMED,
                    parameterPada = named.parameterPada,
                )
            },
            named = true,
        )
    }

    private fun SubantaPada.stem(): String =
        pratipadika.referenceKey()

    private fun failure(
        code: String,
        message: String,
        padas: List<SubantaPada>,
        missingParameters: List<PrakriyaParameter> = emptyList(),
    ): PrakriyaArgumentResolution.Failure {
        val spans = padas.mapNotNull { (it as SourceLocatedNode).sourceSpan }
        val span = spans.takeIf { it.isNotEmpty() }?.let {
            DocumentSourceSpan(it.minOf(DocumentSourceSpan::start), it.maxOf(DocumentSourceSpan::endExclusive))
        }
        return PrakriyaArgumentResolution.Failure(PrakriyaArgumentDiagnostic(
            code = code,
            message = message,
            span = span,
            offendingText = padas.joinToString(" ") { it.sourceText },
            missingParameters = missingParameters,
        ))
    }
}
