package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.103 गुडादिभ्यष्ठञ्: गौडिक. */
object GudadibhyashThanySutra : TaddhitaAffixSutra(
    "4.4.103", "गुडादिभ्यष्ठञ्",
    "गुडादि से तत्र साधु अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.TATRA_SADHU), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(145)
}
