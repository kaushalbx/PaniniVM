package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.29 यावादिभ्यः कन्: यावक, मणिक. */
object YavadibhyahKanSutra : TaddhitaAffixSutra(
    "5.4.29", "यावादिभ्यः कन्",
    "याव आदि से स्वार्थ में कन् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(198)
}
