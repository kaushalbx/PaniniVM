package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.19 कौरव्यमाण्डूकाभ्यां च: कौरव्यायणी, माण्डूकायनी, and आसुरायणी by the vārttika. */
object KauravyaMandukabhyamSutra : StriAffixSutra(
    "4.1.19", "कौरव्यमाण्डूकाभ्यां च",
    "कौरव्य और माण्डूक से ष्फ होता है।",
    "ष्फ", blocks = setOf("4.1.4", "4.1.15", "4.1.63", "4.1.65"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.isIn("कौरव्य", "माण्डूक", "आसुरि")
}
