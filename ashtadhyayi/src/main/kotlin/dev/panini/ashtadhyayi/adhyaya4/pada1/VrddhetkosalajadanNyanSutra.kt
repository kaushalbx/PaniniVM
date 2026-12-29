package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.171 वृद्धेत्कोसलाजादाञ्ञ्यङ्: आम्बष्ठ्य, आवन्त्य, कौसल्य, आजाद्य; पाण्ड्य by the vārttika. */
object VrddhetkosalajadanNyanSutra : TaddhitaAffixSutra(
    "4.1.171", "वृद्धेत्कोसलाजादाञ्ञ्यङ्",
    "वृद्ध, इकारान्त, कोसल और अजाद से ञ्यङ् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ञ्यङ्"), blocks = setOf("4.1.168", "4.1.170", "4.1.95", "4.1.122"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.JANAPADA_KSHATRIYA) && (stem.isVrddhaStem() || stem.varnas.last() == dev.panini.shiksha.Svara.I || stem.isIn("कोसल", "अजाद", "पाण्डु"))
    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.isIn("पाण्डु")) "ड्यण्" else "ञ्यङ्")
}
