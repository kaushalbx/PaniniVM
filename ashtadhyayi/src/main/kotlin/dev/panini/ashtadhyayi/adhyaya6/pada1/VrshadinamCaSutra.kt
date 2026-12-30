package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.203 वृषादीनां च: वृष and the like are accented on their first vowel: वृषः॑, जनः॑, ज्वरः॑. */
object VrshadinamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.203", text = "वृषादीनां च",
    hindiExplanation = "वृष आदि आद्युदात्त होते हैं।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610203,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.shabda?.let { dev.panini.ganapatha.GanaPatha.contains(210, it.word) } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.203 accents the word with ${step.name}.")
    }
}
