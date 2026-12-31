package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.2.51: डाकिनी, कुण्डलिनी, कुटुम्बिनी. */
object KhaladibhyaInirVartika : TaddhitaAffixSutra(
    "vartika:4.2.51:khaladibhya-inih", "खलादिभ्य इनिर्वक्तव्यः",
    "खल आदि से समूह अर्थ में इनि होता है।",
    setOf(DerivationalMeaning.SAMUHA), listOf("इनि"), blocks = setOf("4.2.39", "4.2.47"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("डाक", "कुण्डल", "कुटुम्ब")
    override val feminine get() = true
}
