package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.6 प्रसमुपोदः पादपूरणे: to fill out a quarter of a Vedic verse: प्रप्र, संसम्, उपोप, उदुद् (Kāśikā). */
object PrasamupodahPadapuraneSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.6",
    text = "प्रसमुपोदः पादपूरणे",
    hindiExplanation = "पाद पूरा करने के लिए प्र, सम्, उप, उद् को द्वित्व होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810006,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.undoubled()?.let { it.stem in setOf("प्र", "सम्", "उप", "उद्") && it.sense == DvirvacanaSense.PADAPURANA } == true

    override fun apply(context: DerivationState) = DerivationChange(context.doubled(sutra), "8.1.6: ${context.terms.single().surface} is said twice.")
}
