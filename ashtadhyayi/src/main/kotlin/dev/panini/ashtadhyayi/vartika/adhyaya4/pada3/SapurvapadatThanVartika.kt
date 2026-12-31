package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.4: बालेयार्धिक, गौतमार्धिक: अर्ध with a word before it. */
object SapurvapadatThanVartika : TaddhitaAffixSutra(
    "vartika:4.3.4:sapurvapadat-than", "सपूर्वपदाट् ठञ् वक्तव्यः",
    "पूर्वपद सहित अर्ध से शैषिक अर्थ में ठञ् होता है।",
    TaddhitaArtha.shaishika, listOf("ठञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("आर्ध") || stem.endsWith("अर्ध") && !stem.isIn("अर्ध")
}
