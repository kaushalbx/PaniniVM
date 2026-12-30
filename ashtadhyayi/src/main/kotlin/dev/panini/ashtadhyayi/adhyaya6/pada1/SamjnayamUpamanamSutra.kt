package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.204 संज्ञायामुपमानम्: a word of likeness that has become a name is accented on its first vowel: चञ्चा॑, दासी॑. */
object SamjnayamUpamanamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.204", text = "संज्ञायामुपमानम्",
    hindiExplanation = "संज्ञा में उपमानवाची शब्द आद्युदात्त होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610204,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.shabda?.let { it.says(ShabdaSense.UPAMANA) && it.says(ShabdaSense.SAMJNA) } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.204 accents the word with ${step.name}.")
    }
}
