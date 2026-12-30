package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.191 सर्वस्य सुपि: सर्व is accented on its first vowel before a case ending: सर्वः॑, सर्वौ॑. */
object SarvasyaSupiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.191", text = "सर्वस्य सुपि",
    hindiExplanation = "सुप् परे सर्व आद्युदात्त होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610191,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.sup?.let { it.stem == "सर्व" } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.191 accents the word with ${step.name}.")
    }
}
