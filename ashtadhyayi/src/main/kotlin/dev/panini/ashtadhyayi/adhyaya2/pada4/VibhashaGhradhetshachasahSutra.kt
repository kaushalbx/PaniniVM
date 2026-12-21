package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.78 विभाषा घ्राधेट्शाच्छासः: अघ्रात्, अघ्रासीत्; अधात्, अधासीत्; अशात्, अशासीत् (Kāśikā).
 */
object VibhashaGhradhetshachasahSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.78",
    text = "विभाषा घ्राधेट्शाच्छासः",
    hindiExplanation = "घ्रा, धेट्, शो, छो और षो के बाद परस्मैपद में सिच् का विकल्प से लुक् होता है: अघ्रात्, अघ्रासीत्।",
    type = SutraType.VIBHASHA,
    chapter = 2,
    pada = 4,
    optional = true,
    kramaValue = 240078,
    role = SutraRole.Apavada,
    action = SutraAction.LOPA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    internal val ghradi = setOf("01.1075", "01.1050", "04.0040", "04.0041", "04.0042")

    private fun affix(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.upadesha == "सिँच्" && it.varnas.isNotEmpty() }
        if (index <= 0 || "7.2.73" in context.appliedSutras || context.effectiveContext.requestedSanadi.isNotEmpty()) return null
        if (context.terms.last().sourceTingAffix?.pada != PadaType.PARASMAIPADA) return null
        return context.terms[index].takeIf { context.terms[index - 1].sourceDhatuId in ghradi && context.terms[index - 1].varnas.last() == Svara.AA }
    }

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.removeTerm(requireNotNull(affix(context)).id, sutra), "2.4.78 drops सिच् by luk.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "2.4.78 declined: सिच् stays.", applied = false))
}
