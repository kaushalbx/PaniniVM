package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.7 नौद्व्यचष्ठन्: नाविक, घटिक, बाहुक. */
object NaudvyacashThanSutra : TaddhitaAffixSutra(
    "4.4.7", "नौद्व्यचष्ठन्",
    "नौ और दो अच् वाले प्रातिपदिक से तरति अर्थ में ठन् होता है।",
    setOf(DerivationalMeaning.TARATI), listOf("ठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("नौ") || stem.svaraCount() == 2
}
