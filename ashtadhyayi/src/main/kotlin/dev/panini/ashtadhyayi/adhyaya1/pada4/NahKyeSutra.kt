package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.15 नः क्ये: राजन् + क्यच्, राजीयति; ऊष्मन् + क्यङ्, ऊष्मायते: the न् is dropped by 8.2.7, as of a word. No other stem is one: वाच्यति. */
object NahKyeSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.4.15", text = "नः क्ये",
    hindiExplanation = "क्यच्, क्यङ्, क्यष् परे नकारान्त की ही पद संज्ञा होती है।",
    type = SutraType.SAMJNA, chapter = 1, pada = 4, optional = false, kramaValue = 140015,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val kya = setOf("क्यच्", "क्यङ्", "क्यष्")

    private fun stem(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (stem, affix) -> affix.upadesha in kya && stem.kind == TermKind.PRATIPADIKA &&
        stem.varnas.lastOrNull() == Vyanjana.NA && context.samjnas.none { it.targetId == stem.id && it.samjna == Samjna.PADA } }?.first

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) = requireNotNull(stem(context)).let { DerivationChange(context.withSamjnas(setOf(SamjnaAssignment(it.id, Samjna.PADA))), "1.4.15 makes ${it.surface} a pada before क्य.") }
}
