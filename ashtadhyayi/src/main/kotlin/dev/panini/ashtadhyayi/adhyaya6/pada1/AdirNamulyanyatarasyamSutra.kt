package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.194 आदिर्णमुल्यन्यतरस्याम्: before णमुल् the first vowel may be udātta, or by 6.1.193 the one before the affix. */
object AdirNamulyanyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.194", text = "आदिर्णमुल्यन्यतरस्याम्",
    hindiExplanation = "णमुल् परे आदि विकल्प से उदात्त होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610194,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = SvaraMark.NAMUL in step.marks

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.194 accents the word with ${step.name}.")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(apply(state), DerivationChange(state, "6.1.194 is optional.", applied = false))
}
