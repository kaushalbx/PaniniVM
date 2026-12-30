package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.13 अनुगादिनष्ठक्: आनुगादिक. */
object AnugadinashthakSutra : TaddhitaAffixSutra(
    "5.4.13", "अनुगादिनष्ठक्",
    "अनुगादिन् से सूत्र के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अनुगादिन्")
}
