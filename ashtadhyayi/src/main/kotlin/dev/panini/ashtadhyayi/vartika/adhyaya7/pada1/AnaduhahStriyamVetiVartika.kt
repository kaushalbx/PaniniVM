package dev.panini.ashtadhyayi.vartika.adhyaya7.pada1

import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 7.1.98: अनडुही, अनड्वाही: before the feminine affix अनडुह् may take आम्. */
object AnaduhahStriyamVetiVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:7.1.98:anaduhah-striyam", text = "अनडुहः स्त्रियां वेति वक्तव्यम्",
    hindiExplanation = "स्त्रीत्व में अनडुह् को विकल्प से आम् होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 1, kramaValue = 710098, optional = false,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override val hasAlternatives = true

    override val source = SutraSource.Vartika("7.1.98", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/7/7.1.98.htm")

    private fun place(state: DerivationState): Pair<DerivationTerm, Int>? {
        val (stem, affix) = state.terms.takeLast(2).takeIf { it.size == 2 } ?: return null
        val at = stem.varnas.indexOfLast { it == Svara.U }
        return (stem to at).takeIf { stem.surface == "अनडुह्" && affix.upadesha == "ङीष्" && !affix.itProcessingPending && at >= 0 && sutra !in state.appliedSutras }
    }

    override fun matches(context: DerivationState) = place(context) != null

    /** आम् comes after the last vowel (1.1.47), and the उ before it is व् (6.1.77). */
    override fun apply(context: DerivationState) = requireNotNull(place(context)).let { (stem, at) ->
        DerivationChange(context.replaceTermVarna(stem.id, at, listOf(Vyanjana.VA, Svara.AA), sutra).retaining(sutra), "$text: आम् in ${stem.surface}.") }

    override fun applyAll(state: DerivationState) = listOf(DerivationChange(state.retaining(sutra), "$text: declined."), apply(state))
}
