package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.2.99: बाह्लायन, और्दायन, पार्दायन. */
object BahlyurdipardibhyashCaVartika : TaddhitaAffixSutra(
    "vartika:4.2.99:bahlyurdipardibhyah", "बाह्ल्युर्दिपर्दिभ्यश्चेति वक्तव्यम्",
    "बाह्लि, उर्दि, पर्दि से भी शैषिक अर्थ में ष्फक् होता है।",
    TaddhitaArtha.shaishika, listOf("ष्फक्"), blocks = setOf("4.2.113", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("बाह्लि", "उर्दि", "पर्दि")
}
