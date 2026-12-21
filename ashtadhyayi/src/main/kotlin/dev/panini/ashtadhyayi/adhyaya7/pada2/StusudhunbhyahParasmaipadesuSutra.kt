package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.72 स्तुसुधूञ्भ्यः परस्मैपदेषु: अस्तावीत्, असावीत्, अधावीत्; but अस्तोष्ट, असोष्ट (Kāśikā).
 */
object StusudhunbhyahParasmaipadesuSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.72",
    text = "स्तुसुधूञ्भ्यः परस्मैपदेषु",
    hindiExplanation = "स्तु, सु और धूञ् के बाद परस्मैपद सिच् को इट् आगम होता है: अस्तावीत्, असावीत्, अधावीत्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720072,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.IT_PROCESSING,
), DerivationSutra {
    /** One of the three before a parasmaipada सिच्. */
    internal fun governs(context: DerivationState): Boolean = context.terms.last().sourceTingAffix?.pada == PadaType.PARASMAIPADA &&
        context.terms.any { it.kind == TermKind.DHATU && it.sourceDhatuId in setOf("02.0038", "05.0001", "05.0010", "09.0020") } && context.effectiveContext.requestedSanadi.isEmpty()

    private fun index(context: DerivationState): Int? {
        if (!governs(context) || context.allEffectiveTerms.any { it.id == "it-agama" }) return null
        return context.terms.indexOfFirst { it.upadesha == "सिँच्" && it.varnas.isNotEmpty() }.takeIf { it > 0 && context.terms[it - 1].kind == TermKind.DHATU }
    }

    override fun matches(context: DerivationState) = index(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.insertKvasuIt(requireNotNull(index(context)), sutra), "7.2.72 gives the सिच् its इट्.")
}
