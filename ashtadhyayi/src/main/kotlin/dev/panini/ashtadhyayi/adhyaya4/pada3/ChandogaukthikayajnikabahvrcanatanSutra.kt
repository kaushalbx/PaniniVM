package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.129 छन्दोगौक्थिकयाज्ञिकबह्वृचनटाञ्ञ्यः: छान्दोग्य, औक्थिक्य, याज्ञिक्य, बाह्वृच्य, नाट्य. */
object ChandogaukthikayajnikabahvrcanatanSutra : TaddhitaAffixSutra(
    "4.3.129", "छन्दोगौक्थिकयाज्ञिकबह्वृचनटाञ्ञ्यः",
    "छन्दोग, औक्थिक, याज्ञिक, बह्वृच आदि से प्रकृत अर्थ में ञ्य होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("ञ्य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("छन्दोग", "औक्थिक", "याज्ञिक", "बह्वृच", "नट")
}
