package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.102 तपःसहस्राभ्यां विनीनी: तपस्विन्, सहस्रिन्. */
object TapahsahasrabhyamViniiniSutra : TaddhitaAffixSutra(
    "5.2.102", "तपःसहस्राभ्यां विनीनी",
    "तपस् से विनि और सहस्र से इनि मत्वर्थ में होते हैं।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("विनिँ"), vibhasha = true, blocks = setOf("5.2.115", "5.2.121"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("तपस्", "सहस्र")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.isIn("तपस्")) "विनिँ" else "इनिँ")
}
