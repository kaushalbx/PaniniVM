package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.13 डाबुभाभ्यामन्यतरस्याम्: सीमा, पामा, and in a बहुव्रीहि बहुराजा; the other option is the bare stem of 4.1.11 and 4.1.12. */
object DabUbhabhyamSutra : StriAffixSutra(
    "4.1.13", "डाबुभाभ्यामन्यतरस्याम्",
    "मन्नन्त प्रातिपदिक और अन्नन्त बहुव्रीहि, दोनों से विकल्प से डाप् होता है।",
    "डाप्", blocks = setOf("4.1.5", "4.1.11", "4.1.12"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        ManahSutra.teaches(stem, state) || AnoBahuvriheSutra.teaches(stem, state)
}
