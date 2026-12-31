package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.2.36: तिलपिञ्ज, तिलपेज, sesame that bears no fruit. */
object TilanNishphalatVartika : TaddhitaAffixSutra(
    "vartika:4.2.36:tilan-nishphalat", "तिलान्निष्फलात् पिञ्जपेजौ प्रत्ययौ वक्तव्यौ",
    "तिल से निष्फल के अर्थ में पिञ्ज और पेज होते हैं।",
    setOf(DerivationalMeaning.NISHPHALA), listOf("पिञ्ज", "पेज"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("तिल")
}
