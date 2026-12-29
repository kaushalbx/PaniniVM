package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.137 गर्तोत्तरपदाच्छः: वृकगर्तीय, शृगालगर्तीय. */
object GartottarapadacchahSutra : TaddhitaAffixSutra(
    "4.2.137", "गर्तोत्तरपदाच्छः",
    "सूत्र में कहे शब्दों से शैषिक अर्थ में छ होता है।",
    TaddhitaArtha.shaishika, listOf("छ"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("गर्त")
}
