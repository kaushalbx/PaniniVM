package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.29: अविकट, a flock of sheep. */
object SanghateKatacVartika : TaddhitaAffixSutra(
    "vartika:5.2.29:sanghate-katac", "संघाते कटज् वक्तव्यः",
    "अवि से समूह अर्थ में कटच् होता है।",
    setOf(DerivationalMeaning.SAMUHA), listOf("कटच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अवि")
}
