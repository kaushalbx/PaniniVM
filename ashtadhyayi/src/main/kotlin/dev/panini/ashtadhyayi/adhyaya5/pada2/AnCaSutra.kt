package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.103 अण् च: तापस, साहस्र; ज्यौत्स्न by its vārttika. */
object AnCaSutra : TaddhitaAffixSutra(
    "5.2.103", "अण् च",
    "तपस्, सहस्र और ज्योत्स्नादि से मत्वर्थ में अण् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("अण्"), vibhasha = true, blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("तपस्", "सहस्र", "ज्योत्स्ना", "तमिस्रा") || stem.inGana(182)
}
