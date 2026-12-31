package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.122: पर्वत, मरुत्त. */
object ParvamarudbhyamTanVartika : TaddhitaAffixSutra(
    "vartika:5.2.122:parva-marudbhyam-tan", "पर्वमरुद्भ्यां तन् वक्तव्यः",
    "पर्वन् और मरुत् से मत्वर्थ में तन् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("तन्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पर्वन्", "मरुत्")
}
