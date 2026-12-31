package dev.panini.ashtadhyayi.vartika.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/** Vārttika on 7.1.51: दध्यस्यति, मध्वस्यति; as others teach, दधिस्यति, मधुस्यति. */
object SarvapratipadikebhyoLalasayamVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:7.1.51:sarvapratipadikebhyah", text = "सर्वप्रातिपदिकेभ्यो लालसायामसुग् वक्तव्यः, सुग् वक्तव्यः",
    hindiExplanation = "लालसा में क्यच् परे सब प्रातिपदिकों को असुक्, और दूसरे मत से सुक् होता है: दध्यस्यति, दधिस्यति।",
    type = SutraType.APAVADA, chapter = 7, pada = 1, kramaValue = 710051, optional = false,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, blocks = setOf("7.4.33", "7.4.25"),
), DerivationSutra {
    override val source = SutraSource.Vartika("7.1.51", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/7/7.1.51.htm")

    private fun stem(state: DerivationState) = if (!state.says(DerivationalEnvironment.LALASA) || state.appliedSutras.any { it.startsWith("vartika:7.1.51") }) null
        else state.terms.zipWithNext().firstOrNull { (stem, affix) -> affix.upadesha == "क्यच्" && !affix.itProcessingPending && stem.upadesha !in setOf("क्षीर", "लवण") && stem.varnas.last() is Svara && stem.kind == TermKind.PRATIPADIKA }?.first

    override fun matches(context: DerivationState) = stem(context) != null

    override val hasAlternatives = true

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState) = requireNotNull(stem(state)).let { stem ->
        val last = stem.varnas.last()
        // असुक्: its अ makes यण् of इ and उ (6.1.77) and one अ with अ (6.1.97).
        val joined = when (last) { Svara.I, Svara.II -> listOf(Vyanjana.YA, Svara.A); Svara.U, Svara.UU -> listOf(Vyanjana.VA, Svara.A); Svara.R -> listOf(Vyanjana.RA, Svara.A); else -> listOf(last) }
        listOf(joined + Vyanjana.SA, listOf(last, Vyanjana.SA)).distinct().map {
            DerivationChange(state.replaceTermVarna(stem.id, stem.varnas.lastIndex, it, sutra), "$text: असुक् or सुक् after ${stem.surface}.") } }
}
