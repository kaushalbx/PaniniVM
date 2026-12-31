package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.157 उदीचां वृद्धादगोत्रात्: आम्रगुप्तायनि, आम्रगुप्ति. */
object UdicamVrddhadagotratSutra : TaddhitaAffixSutra(
    "4.1.157", "उदीचां वृद्धादगोत्रात्",
    "आम्रगुप्त से प्रकृत अर्थ में फिञ् विकल्प से होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("फिञ्"), vibhasha = true, blocks = setOf("4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("आम्रगुप्त", "वासिन्") || stem.isVrddhaStem() && stem.endsWith("पुत्र")
}
