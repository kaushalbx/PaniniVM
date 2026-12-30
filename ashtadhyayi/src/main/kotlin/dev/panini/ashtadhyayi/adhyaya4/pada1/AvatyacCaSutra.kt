package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.75 आवट्याच्च: आवट्या; in the eastern view आवट्यायनी. */
object AvatyacCaSutra : StriAffixSutra(
    "4.1.75", "आवट्याच्च",
    "आवट्य से चाप् होता है।",
    "चाप्", blocks = setOf("4.1.4", "4.1.16", "4.1.63"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.isIn("आवट्य")
}
