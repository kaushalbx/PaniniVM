package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.47 तदस्मिन् वृद्ध्यायलाभशुल्कोपदा दीयते: पञ्चक, सप्तक. */
object TadasminVrddhyayalabhashulkopadaSutra : TaddhitaAffixSutra(
    "5.1.47", "तदस्मिन् वृद्ध्यायलाभशुल्कोपदा दीयते",
    "पञ्चन्, सप्तन् से वह इसमें दिया जाता है के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.ASMIN_DIYATE), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पञ्चन्", "सप्तन्")
}
