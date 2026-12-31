package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.120: सामिधेन्य, the verse said as the fuel is laid. */
object SamidhamAdhaneVartika : TaddhitaAffixSutra(
    "vartika:4.3.120:samidham-adhane", "समिधामाधाने षेण्यण्",
    "समिध् से आधान के अर्थ में षेण्यण् होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("षेण्यण्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("समिध्")
}
