package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.2.104: औत्तराह, of the north. */
object UttaradAhanVartika : TaddhitaAffixSutra(
    "vartika:4.2.104:uttarad-ahan", "उत्तरादाहञ्",
    "उत्तर से शैषिक अर्थ में आहञ् होता है।",
    TaddhitaArtha.shaishika, listOf("आहञ्"), vibhasha = true, blocks = setOf("4.2.114", "4.2.138"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("उत्तर")
}
