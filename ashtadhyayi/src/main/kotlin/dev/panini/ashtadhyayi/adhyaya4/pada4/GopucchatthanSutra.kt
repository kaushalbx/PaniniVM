package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.6 गोपुच्छाट्ठञ्: गौपुच्छिक. */
object GopucchatthanSutra : TaddhitaAffixSutra(
    "4.4.6", "गोपुच्छाट्ठञ्",
    "गोपुच्छ से प्रकृत अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.TARATI), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("गोपुच्छ")
}
