package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.99 प्रतिजनादिभ्यः खञ्: प्रातिजनीन, सांयुगीन. */
object PratijanadibhyahKhanySutra : TaddhitaAffixSutra(
    "4.4.99", "प्रतिजनादिभ्यः खञ्",
    "प्रतिजनादि से तत्र साधु अर्थ में खञ् होता है।",
    setOf(DerivationalMeaning.TATRA_SADHU), listOf("खञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(143)
}
