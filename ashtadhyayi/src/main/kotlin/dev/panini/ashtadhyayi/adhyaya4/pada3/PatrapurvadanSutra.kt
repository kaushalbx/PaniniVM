package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.122 पत्रपूर्वादञ्: आश्वरथ, औष्ट्ररथ, गार्दभरथ. */
object PatrapurvadanSutra : TaddhitaAffixSutra(
    "4.3.122", "पत्रपूर्वादञ्",
    "अश्वरथ, उष्ट्ररथ, गर्दभरथ से प्रकृत अर्थ में अञ् होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("अञ्"), blocks = setOf("4.3.121"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अश्वरथ", "उष्ट्ररथ", "गर्दभरथ")
}
