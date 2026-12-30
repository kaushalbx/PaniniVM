package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.218 चङ्यन्यतरस्याम्: the last vowel but one of a stem in चङ् may be udātta: मा हि ची॒कर॑ताम्, ची॒क॒रता॑म्. */
object CangyanyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.218", text = "चङ्यन्यतरस्याम्",
    hindiExplanation = "चङन्त का उपोत्तम विकल्प से उदात्त होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610218,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = SvaraMark.CANG in step.marks && step.first >= 1

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.first - 1, sutra), "6.1.218 accents the word with ${step.name}.")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(apply(state), DerivationChange(state, "6.1.218 is optional.", applied = false))
}
