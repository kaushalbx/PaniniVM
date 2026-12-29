package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.48 कलाप्यश्वत्थयवबुसाद्वुन्: कलापक, अश्वत्थक, यवबुसक. */
object KalapyashvatthayavabusadvunSutra : TaddhitaAffixSutra(
    "4.3.48", "कलाप्यश्वत्थयवबुसाद्वुन्",
    "कलापिन्, अश्वत्थ, यवबुस से उस काल में देय ऋण के अर्थ में वुन् होता है।",
    setOf(DerivationalMeaning.DEYA_RNA), listOf("वुन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कलापिन्", "अश्वत्थ", "यवबुस")
}
