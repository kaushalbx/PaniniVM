package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.179 षट्त्रिचतुर्भ्यो हलादिः: a consonant-initial case ending is udātta after a षट्, त्रि or चतुर्: ष॒ड्भिः, त्रि॒भिः, प॒ञ्चा॒नाम् (Kāśikā).
 */
object ShattricaturbhyoHaladihSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.179",
    text = "षट्त्रिचतुर्भ्यो हलादिः",
    hindiExplanation = "षट्संज्ञक, त्रि और चतुर् से परे हलादि विभक्ति उदात्त होती है: षड्भिः, त्रिभिः, चतुर्णाम्।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610179,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.SHAT_HALADI in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.first, sutra), "6.1.179 accents the word with ${step.name}.")
    }
}
