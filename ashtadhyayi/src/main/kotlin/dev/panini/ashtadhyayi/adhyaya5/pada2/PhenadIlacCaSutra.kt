package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.99 फेनादिलच् च: फेनिल, फेनल, फेनवत्. */
object PhenadIlacCaSutra : TaddhitaAffixSutra(
    "5.2.99", "फेनादिलच् च",
    "फेन से मत्वर्थ में इलच् और लच् होते हैं।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("इलच्", "लच्"), vibhasha = true, blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("फेन")
}
