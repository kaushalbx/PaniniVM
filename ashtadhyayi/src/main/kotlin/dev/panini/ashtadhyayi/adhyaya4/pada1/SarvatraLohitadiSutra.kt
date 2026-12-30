package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.18 सर्वत्र लोहितादिकतन्तेभ्यः: लौहित्यायनी, कात्यायनी. The words are those of गर्गादि from लोहित to कत, with शकल after them, in their यञ्. */
object SarvatraLohitadiSutra : StriAffixSutra(
    "4.1.18", "सर्वत्र लोहितादिकतन्तेभ्यः",
    "लोहित से कत तक के यञन्त प्रातिपदिकों से नित्य ष्फ होता है।",
    "ष्फ", blocks = setOf("4.1.4", "4.1.16", "4.1.17", "4.1.63"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.surface in stems && stem.madeWith("यञ्") && state.says(DerivationalEnvironment.GOTRA)

    private val stems = setOf("लौहित्य", "शांसित्य", "बाभ्रव्य", "वाल्गव्य", "माण्डव्य", "गाण्डव्य", "शाङ्कव्य", "लैगव्य", "गौहलव्य", "मान्तव्य", "माङ्क्षव्य",
        "आलिगव्य", "जैगीषव्य", "मानव्य", "तान्तव्य", "सौनव्य", "काथक्य", "कान्थक्य", "आर्क्ष्य", "वार्क्ष्य", "तानव्य", "तारुक्ष्य", "तालुक्ष्य", "ताण्ड्य",
        "वातण्ड्य", "काप्य", "कात्य", "शाकल्य")
}
