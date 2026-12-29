package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.108 अङ्गुल्यादिभ्यष्ठक्: आङ्गुलिक, भारुजिक. */
object AngulyadibhyashThakSutra : TaddhitaAffixSutra(
    "5.3.108", "अङ्गुल्यादिभ्यष्ठक्",
    "अङ्गुलि आदि से उसके समान के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.IVARTHA), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(193)
}
