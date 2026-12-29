package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.7 खलयवमाषतिलवृषब्रह्मणश्च: खल्य, यव्य, माष्य, तिल्य, वृष्य, ब्रह्मण्य. */
object KhalayavamashatilavrshabrahmanashCaSutra : TaddhitaAffixSutra(
    "5.1.7", "खलयवमाषतिलवृषब्रह्मणश्च",
    "खल आदि से हित अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.HITA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("खल", "यव", "माष", "तिल", "वृष", "ब्रह्मन्")
}
