package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.11 श्वगणाट्ठञ्च: श्वागणिक, श्वगणिक. */
object ShvaganatthancaSutra : TaddhitaAffixSutra(
    "4.4.11", "श्वगणाट्ठञ्च",
    "श्वगण से प्रकृत अर्थ में ठञ् और ष्ठन् होता है।",
    setOf(DerivationalMeaning.CARATI), listOf("ठञ्", "ष्ठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("श्वगण")
}
