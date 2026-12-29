package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.97 महाराजाट्ठञ्: माहाराजिक. */
object MaharajatthanSutra : TaddhitaAffixSutra(
    "4.3.97", "महाराजाट्ठञ्",
    "महाराज से वह इसकी भक्ति है के अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.BHAKTI), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("महाराज")
}
