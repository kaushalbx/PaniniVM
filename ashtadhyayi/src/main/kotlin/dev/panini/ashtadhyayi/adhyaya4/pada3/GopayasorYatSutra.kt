package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.160 गोपयसोर्यत्: गव्य, पयस्य. */
object GopayasorYatSutra : TaddhitaAffixSutra(
    "4.3.160", "गोपयसोर्यत्",
    "गो और पयस् से विकार अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("यत्"), blocks = setOf("4.3.143", "4.3.144"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("गो", "पयस्")
}
