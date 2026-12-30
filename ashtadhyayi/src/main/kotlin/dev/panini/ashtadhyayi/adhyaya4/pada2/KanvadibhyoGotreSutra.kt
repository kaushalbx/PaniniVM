package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.111 कण्वादिभ्यो गोत्रे: काण्व, गौकक्ष. */
object KanvadibhyoGotreSutra : TaddhitaAffixSutra(
    "4.2.111", "कण्वादिभ्यो गोत्रे",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अण् होता है।",
    TaddhitaArtha.shaishika, listOf("अण्"), blocks = setOf("4.3.126", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.madeWith("यञ्") && stem.isIn("काण्व्य", "गौकक्ष्य", "शाकल्य", "आगस्त्य", "कौण्डिन्य", "याज्ञवल्क्य")
}
