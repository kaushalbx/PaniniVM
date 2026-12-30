package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.215 विभाषा वेण्विन्धानयोः: वेणु and इन्धान may be accented on their first vowel: वेणुः॑, वे॒णुः; इन्धा॑नः, इ॒न्धा॒नः. */
object VibhashaVenvindhanayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.215", text = "विभाषा वेण्विन्धानयोः",
    hindiExplanation = "वेणु और इन्धान विकल्प से आद्युदात्त होते हैं।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610215,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.shabda?.let { it.word in setOf("वेणु", "इन्धान") } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.215 accents the word with ${step.name}.")
    }

    override val hasAlternatives = true

    /** Else the word keeps its own accent. */
    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(apply(state), DerivationChange(state, "6.1.215 is optional: the word keeps its accent."))
}
