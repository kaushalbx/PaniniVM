package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.2.162: विधुर. */
object VyadhehSamprasaranamVartika : KrtAffixSutra(
    "vartika:3.2.162:vyadheh-samprasaranam", "व्यधेः संप्रसारणं कुरच्च वक्तव्यः",
    "व्यध् से शील अर्थ में कुरच् होता है और सम्प्रसारण होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("कुरच्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("व्यध्")

    override fun rootForm(ask: KrtAsk): String? = "विध्"
}
