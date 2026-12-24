package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.170 अञ्चेश्छन्दस्यसर्वनामस्थानम्: in the Veda a weak case ending after अञ्च् is udātta, against 6.1.222: द॒धी॒चः, प्र॒ती॒चः (Kāśikā).
 */
object AncesChandasySutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.170",
    text = "अञ्चेश्छन्दस्यसर्वनामस्थानम्",
    hindiExplanation = "वेद में अञ्च् से परे असर्वनामस्थान विभक्ति उदात्त होती है: दधीचः, प्रतीचः।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610170,
    role = SutraRole.Apavada,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.ANC_VIBHAKTI in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.first, sutra), "6.1.170 accents the word with ${step.name}.")
    }
}
