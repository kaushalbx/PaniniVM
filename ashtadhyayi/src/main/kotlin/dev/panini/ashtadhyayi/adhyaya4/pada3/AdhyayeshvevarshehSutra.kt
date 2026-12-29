package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.69 अध्यायेष्वेवर्षेः: वासिष्ठिक, वैश्वामित्रिक. */
object AdhyayeshvevarshehSutra : TaddhitaAffixSutra(
    "4.3.69", "अध्यायेष्वेवर्षेः",
    "वसिष्ठ, विश्वामित्र से प्रकृत अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.VYAKHYANA), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वसिष्ठ", "विश्वामित्र")
}
