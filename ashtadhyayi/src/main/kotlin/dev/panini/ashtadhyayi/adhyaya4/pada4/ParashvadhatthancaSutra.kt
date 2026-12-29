package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.58 परश्वधाट्ठञ्च: पारश्वधिक. */
object ParashvadhatthancaSutra : TaddhitaAffixSutra(
    "4.4.58", "परश्वधाट्ठञ्च",
    "परश्वध से प्रकृत अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.PRAHARANA), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("परश्वध")
}
