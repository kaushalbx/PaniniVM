package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.107 दिक्पूर्वपदादसंज्ञायां ञः: पौर्वशाल, दाक्षिणशाल, आपरशाल. */
object DikpurvapadadasamjnayamSutra : TaddhitaAffixSutra(
    "4.2.107", "दिक्पूर्वपदादसंज्ञायां ञः",
    "पूर्वशाला, दक्षिणशाला, अपरशाला, उत्तरशाला से शैषिक अर्थ में ञ होता है।",
    TaddhitaArtha.shaishika, listOf("ञ"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पूर्वशाला", "दक्षिणशाला", "अपरशाला", "उत्तरशाला")
}
