package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.30 सोमाट्ट्यण्: सौम्य. */
object SomatTyanSutra : TaddhitaAffixSutra(
    "4.2.30", "सोमाट्ट्यण्",
    "सोम से सास्य देवता अर्थ में ट्यण् होता है।",
    setOf(DerivationalMeaning.DEVATA), listOf("ट्यण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सोम")
}
