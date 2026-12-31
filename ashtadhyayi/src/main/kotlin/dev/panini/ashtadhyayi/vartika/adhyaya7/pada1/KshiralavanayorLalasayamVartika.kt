package dev.panini.ashtadhyayi.vartika.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/** Vārttika on 7.1.51: क्षीरस्यति, लवणस्यति, of craving. */
object KshiralavanayorLalasayamVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:7.1.51:kshira-lavanayoh", text = "क्षीरलवणयोर्लालसायामिति वक्तव्यम्",
    hindiExplanation = "लालसा में क्यच् परे क्षीर और लवण को असुक् होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 1, kramaValue = 710051, optional = false,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, blocks = setOf("7.4.33", "7.4.25"),
), DerivationSutra {
    override val source = SutraSource.Vartika("7.1.51", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/7/7.1.51.htm")

    private fun stem(state: DerivationState) = if (!state.says(DerivationalEnvironment.LALASA) || state.appliedSutras.any { it.startsWith("vartika:7.1.51") }) null
        else state.terms.zipWithNext().firstOrNull { (stem, affix) -> affix.upadesha == "क्यच्" && !affix.itProcessingPending && stem.upadesha in setOf("क्षीर", "लवण") && stem.varnas.last() == Svara.A }?.first

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Svara.A, Vyanjana.SA), sutra), "$text: असुक् after ${stem.surface}.") }
}
