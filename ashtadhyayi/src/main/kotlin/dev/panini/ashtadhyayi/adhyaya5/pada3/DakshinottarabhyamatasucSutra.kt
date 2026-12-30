package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.28 दक्षिणोत्तराभ्यामतसुच्: दक्षिणतः, उत्तरतः. */
object DakshinottarabhyamatasucSutra : TaddhitaAffixSutra(
    "5.3.28", "दक्षिणोत्तराभ्यामतसुच्",
    "दक्षिण, उत्तर से सूत्र के अर्थ में अतसुच् होता है।",
    setOf(DerivationalMeaning.DIGDESHAKALA), listOf("अतसुँच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("दक्षिण", "उत्तर")
}
