package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.132 वाह ऊठ्: in a भ stem in वाह् the व् becomes ऊठ्. The आ after it is one with the ऊ (6.1.108), and the अ before it makes औ with it (6.1.89
 * एत्येधत्यूठ्सु): प्रष्ठौहः, प्रष्ठौही. Those two joinings are within the one stem, so they are made here.
 */
object VahaUthSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.132",
    text = "वाह ऊठ्",
    hindiExplanation = "भ-संज्ञक वाह् अन्त वाले अङ्ग के व् को ऊठ् सम्प्रसारण होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640132,
    stage = SutraStage.ANGAKARYA,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun stem(state: DerivationState): DerivationTerm? {
        if (state.terms.size < 2) return null
        val stem = state.terms[state.terms.size - 2]
        val affix = state.terms.last()
        if (stem.kind != TermKind.PRATIPADIKA || stem.compoundHeadUpadesha != "वाह्" || stem.varnas.takeLast(4) != "अवाह्".toVarnas()) return null
        return stem.takeIf { state.bhaBeforeNgi() != null || affix.id in ancBhaVowelSups && !affix.itProcessingPending && affix.varnas.firstOrNull() is Svara }
    }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.replaceTermVarnaRange(stem.id, stem.varnas.size - 4, 4, "औह्".toVarnas(), emptyMap(), sutra), "6.4.132 with 6.1.108 and 6.1.89: वाह् is ऊह्, and अ + ऊ is औ.")
    }
}
