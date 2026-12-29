package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.119 शतसहस्रान्ताच्च निष्कात्: नैष्कशतिक, नैष्कसहस्रिक. */
object ShatasahasrantacCaSutra : TaddhitaAffixSutra(
    "5.2.119", "शतसहस्रान्ताच्च निष्कात्",
    "निष्क से परे शत और सहस्र अन्त वाले से मत्वर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("ठञ्"), blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("निष्कशत", "निष्कसहस्र")
}
