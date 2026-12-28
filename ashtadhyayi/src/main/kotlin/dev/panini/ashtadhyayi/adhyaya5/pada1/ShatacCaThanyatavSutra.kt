package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.21 शताच्च ठन्यतावशते: शतिक, शत्य. */
object ShatacCaThanyatavSutra : TaddhitaAffixSutra(
    "5.1.21", "शताच्च ठन्यतावशते",
    "शत से आर्हीय अर्थों में ठन् और यत् होते हैं।",
    TaddhitaArtha.arhiya, listOf("ठन्", "यत्"), blocks = setOf("5.1.22"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शत")
}
