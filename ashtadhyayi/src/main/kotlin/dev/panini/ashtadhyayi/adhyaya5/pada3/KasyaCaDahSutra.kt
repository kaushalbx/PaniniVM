package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.72 कस्य च दः: धकित्, हिरकुत्, पृथकत्: with अकच् the last क् of an indeclinable is द्. */
object KasyaCaDahSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.72", text = "कस्य च दः",
    hindiExplanation = "अकच् के साथ अव्यय के अन्त्य क को द होता है।",
    type = SutraType.APAVADA, chapter = 5, pada = 3, optional = false, kramaValue = 530072,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("8.2.30", "8.2.39", "8.4.56"),
), DerivationSutra {
    private fun stem(state: DerivationState) = state.terms.singleOrNull()?.takeIf { "5.3.71" in state.appliedSutras && it.kind == TermKind.PRATIPADIKA && it.varnas.last() == Vyanjana.KA }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.replaceTermVarnaRange(stem.id, stem.varnas.lastIndex, 1, listOf(Vyanjana.DA), emptyMap(), sutra), "5.3.72 puts द् for the last क्.")
    }
}
