package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.53 किसरादिभ्यः ष्ठन्: किसरिक, नरदिक. */
object KisaradibhyahShthanSutra : TaddhitaAffixSutra(
    "4.4.53", "किसरादिभ्यः ष्ठन्",
    "किसर, नरद, नलद, सुमङ्गल आदि से प्रकृत अर्थ में ष्ठन् होता है।",
    setOf(DerivationalMeaning.PANYA), listOf("ष्ठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("किसर", "नरद", "नलद", "सुमङ्गल", "तगर", "गुग्गुलु", "उशीर", "हरिद्रा")
}
