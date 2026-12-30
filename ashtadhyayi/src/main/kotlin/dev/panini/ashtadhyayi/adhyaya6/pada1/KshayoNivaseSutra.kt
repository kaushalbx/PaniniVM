package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.201 क्षयो निवासे: क्षय as a dwelling is accented on its first vowel: क्षयः॑; else क्ष॒यः. */
object KshayoNivaseSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.201", text = "क्षयो निवासे",
    hindiExplanation = "निवास अर्थ में क्षय आद्युदात्त होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610201,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.shabda?.let { it.word == "क्षय" && it.says(ShabdaSense.NIVASA) } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.201 accents the word with ${step.name}.")
    }
}
