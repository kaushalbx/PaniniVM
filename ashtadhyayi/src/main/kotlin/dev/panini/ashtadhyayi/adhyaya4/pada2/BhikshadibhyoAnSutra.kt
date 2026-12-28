package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.38 भिक्षादिभ्योऽण्: भैक्ष, यौवत. */
object BhikshadibhyoAnSutra : TaddhitaAffixSutra(
    "4.2.38", "भिक्षादिभ्योऽण्",
    "भिक्षादि से समूह अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.SAMUHA), listOf("अण्"), blocks = setOf("4.2.47"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(72) || stem.isIn("भिक्षा", "गर्भिणी")
}
