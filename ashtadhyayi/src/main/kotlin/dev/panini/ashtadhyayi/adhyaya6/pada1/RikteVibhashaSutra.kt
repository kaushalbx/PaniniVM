package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.208 रिक्ते विभाषा: रिक्त may be accented on its first vowel: रिक्तः॑, रि॒क्तः. */
object RikteVibhashaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.208", text = "रिक्ते विभाषा",
    hindiExplanation = "रिक्त विकल्प से आद्युदात्त होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610208,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.shabda?.let { it.word == "रिक्त" } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.208 accents the word with ${step.name}.")
    }

    override val hasAlternatives = true

    /** Else the word keeps its own accent. */
    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(apply(state), DerivationChange(state, "6.1.208 is optional: the word keeps its accent."))
}
