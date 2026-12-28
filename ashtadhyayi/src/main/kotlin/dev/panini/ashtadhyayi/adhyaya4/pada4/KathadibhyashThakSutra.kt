package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.102 कथादिभ्यष्ठक्: काथिक, वैकथिक. */
object KathadibhyashThakSutra : TaddhitaAffixSutra(
    "4.4.102", "कथादिभ्यष्ठक्",
    "कथादि से तत्र साधु अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.TATRA_SADHU), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(144)
}
