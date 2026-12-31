package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.23: चिरत्न, परुत्त्न, परारित्न. */
object CiraparutparAribhyasTnahVartika : TaddhitaAffixSutra(
    "vartika:4.3.23:cira-parut-pararibhyas-tnah", "चिरपरुत्परारिभ्यस्त्नो वक्तव्यः",
    "चिर, परुत् और परारि से शैषिक अर्थ में त्न होता है।",
    TaddhitaArtha.shaishika, listOf("त्न"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("चिर", "परुत्", "परारि")
}
