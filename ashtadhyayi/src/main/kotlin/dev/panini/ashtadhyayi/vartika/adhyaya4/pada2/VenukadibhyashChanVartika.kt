package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.2.138: वैणुकीय, वैत्रकीय. */
object VenukadibhyashChanVartika : TaddhitaAffixSutra(
    "vartika:4.2.138:venukadibhyash-chan", "वेणुकादिभ्यश्छण् वक्तव्यः",
    "वेणुक आदि से शैषिक अर्थ में छण् होता है।",
    TaddhitaArtha.shaishika, listOf("छण्"), blocks = setOf("4.2.114", "4.2.138"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वेणुक", "वेत्रक")
}
