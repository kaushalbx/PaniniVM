package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.81 दैवयज्ञिशौचिवृक्षिसात्यमुग्रिकाण्ठेविद्धिभ्योऽन्यतरस्याम्: दैवयज्ञ्या or दैवयज्ञी, by 4.1.65. */
object DaivayajniSutra : StriAffixSutra(
    "4.1.81", "दैवयज्ञिशौचिवृक्षिसात्यमुग्रिकाण्ठेविद्धिभ्योऽन्यतरस्याम्",
    "दैवयज्ञि आदि चार से विकल्प से ष्यङ् होता है।",
    "ष्यङ्", blocks = setOf("4.1.65"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.isIn("दैवयज्ञि", "शौचिवृक्षि", "सात्यमुग्रि", "काण्ठेविद्धि")

    override fun shape(state: DerivationState, stem: DerivationTerm) = state.stemBecomes(stem, stem.varnas.dropLast(1))
}
