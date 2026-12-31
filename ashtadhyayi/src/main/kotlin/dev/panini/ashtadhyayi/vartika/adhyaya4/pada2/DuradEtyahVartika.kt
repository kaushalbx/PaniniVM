package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.2.104: दूरेत्य, from afar. */
object DuradEtyahVartika : TaddhitaAffixSutra(
    "vartika:4.2.104:durad-etyah", "दूरादेत्यः",
    "दूर से शैषिक अर्थ में एत्य होता है।",
    TaddhitaArtha.shaishika, listOf("एत्य"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("दूर")
}
