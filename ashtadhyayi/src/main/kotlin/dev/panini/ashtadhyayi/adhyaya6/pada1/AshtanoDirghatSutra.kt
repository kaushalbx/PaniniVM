package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.172 अष्टनो दीर्घात्: अ॒ष्टा॒भिः, अ॒ष्टा॒भ्यः, अ॒ष्टा॒सु; it sets aside 6.1.180 (Kāśikā).
 */
object AshtanoDirghatSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.172",
    text = "अष्टनो दीर्घात्",
    hindiExplanation = "दीर्घान्त अष्टन् के बाद असर्वनामस्थान विभक्ति उदात्त होती है: अष्टाभिः।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610172,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.ASHTAN_DIRGHA in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.first, sutra), "6.1.172 accents the word with ${step.name}.")
    }
}
