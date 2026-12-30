package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.207 आशितः कर्ता: आशित, said of the one who has eaten, is accented on its first vowel: आशि॑तः. */
object AshitahKartaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.207", text = "आशितः कर्ता",
    hindiExplanation = "कर्तृवाची आशित आद्युदात्त होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610207,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.shabda?.let { it.word == "आशित" && it.says(ShabdaSense.KARTR) } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.207 accents the word with ${step.name}.")
    }
}
