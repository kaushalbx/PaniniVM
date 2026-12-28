package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.77 धुरो यड्ढकौ: धुर्य, धौरेय. */
object DhuroYaddhakauSutra : TaddhitaAffixSutra(
    "4.4.77", "धुरो यड्ढकौ",
    "धुर् से वहति अर्थ में यत् और ढक् होते हैं।",
    setOf(DerivationalMeaning.VAHATI), listOf("यत्", "ढक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("धुर्")
}
