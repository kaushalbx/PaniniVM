package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.206 शुष्कधृष्टौ: शुष्क and धृष्ट are accented on their first vowel: शुष्कः॑, धृष्टः॑. */
object ShushkadhrshtauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.206", text = "शुष्कधृष्टौ",
    hindiExplanation = "शुष्क और धृष्ट आद्युदात्त होते हैं।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610206,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.shabda?.let { it.word in setOf("शुष्क", "धृष्ट") } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.206 accents the word with ${step.name}.")
    }
}
