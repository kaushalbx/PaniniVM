package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.7 उपर्यध्यधसः सामीप्ये: for nearness: उपर्युपरि ग्रामम्, अध्यधि ग्रामम्, अधोऽधो नगरम् (Kāśikā). */
object UparyadhyadhasahSamipyeSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.7",
    text = "उपर्यध्यधसः सामीप्ये",
    hindiExplanation = "सामीप्य में उपरि, अधि, अधस् को द्वित्व होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810007,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.undoubled()?.let { it.stem in setOf("उपरि", "अधि", "अधस्") && it.sense == DvirvacanaSense.SAMIPYA } == true

    override fun apply(context: DerivationState) = DerivationChange(context.doubled(sutra), "8.1.7: ${context.terms.single().surface} is said twice.")
}
