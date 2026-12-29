package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.95: क्रोष्टु is क्रोष्टृ, as if made with तृच्, before a सर्वनामस्थान other than that of address: क्रोष्टा, क्रोष्टारौ; but क्रोष्टून्.
 */
object TrjvatKrostuhSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.95",
    text = "तृज्वत्क्रोष्टुः",
    hindiExplanation = "सम्बुद्धि से भिन्न सर्वनामस्थान परे क्रोष्टु शब्द तृच्-अन्त के समान होता है: क्रोष्टा, क्रोष्टारौ।",
    type = SutraType.ATIDESHA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710095,
    role = SutraRole.Atidesha,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (stem, sup) = context.stemBeforeSup() ?: return false
        return stem.upadesha == "क्रोष्टु" && context.isStrongSup(sup, notInAddress = true)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val (stem, _) = requireNotNull(context.stemBeforeSup())
        return DerivationChange(context.krostuAsTrc(stem, sutra), "7.1.95 makes क्रोष्टु like a stem in तृच्: क्रोष्टृ.")
    }
}
