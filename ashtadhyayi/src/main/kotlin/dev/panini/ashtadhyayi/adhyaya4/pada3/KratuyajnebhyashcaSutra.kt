package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.68 क्रतुयज्ञेभ्यश्च: आग्निष्टोमिक, वाजपेयिक, राजसूयिक, पाकयज्ञिक. */
object KratuyajnebhyashcaSutra : TaddhitaAffixSutra(
    "4.3.68", "क्रतुयज्ञेभ्यश्च",
    "अग्निष्टोम, वाजपेय, राजसूय, पाकयज्ञ आदि से प्रकृत अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.VYAKHYANA), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अग्निष्टोम", "वाजपेय", "राजसूय", "पाकयज्ञ", "नवयज्ञ")
}
