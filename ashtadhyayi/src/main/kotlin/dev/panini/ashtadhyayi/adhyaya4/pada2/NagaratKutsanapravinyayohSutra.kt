package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.128 नगरात् कुत्सनप्रावीण्ययोः: नागरक. */
object NagaratKutsanapravinyayohSutra : TaddhitaAffixSutra(
    "4.2.128", "नगरात् कुत्सनप्रावीण्ययोः",
    "नगर से शैषिक अर्थ में वुञ् होता है।",
    TaddhitaArtha.shaishika, listOf("वुञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("नगर") && state.says(DerivationalEnvironment.KUTSANA_PRAVINYA)
}
