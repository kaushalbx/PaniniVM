package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.2.172: धृष्णज्. */
object DhrsheshCaVartika : KrtAffixSutra(
    "vartika:3.2.172:dhrshesh-ca", "धृषेश्चेति वक्तव्यम्",
    "धृष् से शील अर्थ में नजिङ् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("नजिँङ्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("धृष्")
}
