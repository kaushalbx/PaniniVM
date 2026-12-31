package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.10: पौरुषेय, what is made of a man, a crowd of men, a book by a man. */
object PurushadVadhavikaraVartika : TaddhitaAffixSutra(
    "vartika:5.1.10:purushad-vadha", "पुरुषाद् वधविकारसमूहतेनकृतेष्विति वक्तव्यम्",
    "पुरुष से विकार, समूह और उसके रचे ग्रन्थ के अर्थ में ढञ् होता है।",
    setOf(DerivationalMeaning.VIKARA, DerivationalMeaning.SAMUHA, DerivationalMeaning.KRTA_GRANTHA), listOf("ढञ्"), blocks = setOf("4.3.140", "4.3.143"), ungoverned = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पुरुष")
}
