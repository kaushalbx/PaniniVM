package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.210 नित्यं मन्त्रे: in a mantra they always are: जुष्ट॑म्, अर्पि॑तम्. */
object NityamMantreJushtaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.210", text = "नित्यं मन्त्रे",
    hindiExplanation = "मन्त्र में वे नित्य आद्युदात्त होते हैं।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610210,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.shabda?.let { it.word in setOf("जुष्ट", "अर्पित") && it.says(ShabdaSense.MANTRA) } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.210 accents the word with ${step.name}.")
    }
}
