package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.96 कुलकुक्षिग्रीवाभ्यः श्वास्यलंकारेषु: कौलेयक, कौक्षेयक, ग्रैवेयक. */
object KulakukshigrivabhyahSutra : TaddhitaAffixSutra(
    "4.2.96", "कुलकुक्षिग्रीवाभ्यः श्वास्यलंकारेषु",
    "कुल, कुक्षि, ग्रीवा से शैषिक अर्थ में ढकञ् होता है।",
    TaddhitaArtha.shaishika, listOf("ढकञ्"), blocks = setOf("4.2.127", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कुल", "कुक्षि", "ग्रीवा") && state.says(DerivationalEnvironment.SHVA_ASI_ALANKARA)
}
