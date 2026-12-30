package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.130 पादः पत्: द्विपदः, सुपदा. A भ stem in पाद् has पद्. */
object PadahPatSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.130", text = "पादः पत्",
    hindiExplanation = "पाद् अन्त वाले भसंज्ञक अङ्ग के पाद् को पद् आदेश होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640130,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
), DerivationSutra {
    private val paad = "पाद्".toVarnas()

    private fun stem(state: DerivationState): DerivationTerm? {
        if (state.terms.size < 2) return null
        val stem = state.terms[state.terms.size - 2]
        if (stem.kind != TermKind.PRATIPADIKA || stem.compoundHeadUpadesha != "पाद" || stem.varnas.takeLast(3) != paad) return null
        val affix = state.terms.last()
        if (affix.itProcessingPhase != ItProcessingPhase.PROCESSED) return null
        return stem.takeIf { state.bhaJunction() != null || state.bhaBeforeNgi() != null || affix.upadesha == "टाप्" || affix.id in ancBhaVowelSups && affix.varnas.firstOrNull() is Svara }
    }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.size - 2, listOf(Svara.A), sutra), "6.4.130 puts पद् for पाद् in ${stem.surface}.")
    }
}
