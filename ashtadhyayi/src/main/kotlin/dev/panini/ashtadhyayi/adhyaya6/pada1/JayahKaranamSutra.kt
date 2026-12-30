package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.202 जयः करणम्: जय as the means of winning is accented on its first vowel: जयः॑; else ज॒यः. */
object JayahKaranamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.202", text = "जयः करणम्",
    hindiExplanation = "करण अर्थ में जय आद्युदात्त होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610202,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.shabda?.let { it.word == "जय" && it.says(ShabdaSense.KARANA) } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.202 accents the word with ${step.name}.")
    }
}
