package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.82 द्विगोर्यप्: द्विमास्य, त्रिमास्य. */
object DvigoryapSutra : TaddhitaAffixSutra(
    "5.1.82", "द्विगोर्यप्",
    "द्विमास, त्रिमास से उतनी आयु वाले के अर्थ में यप् होता है।",
    setOf(DerivationalMeaning.VAYASI), listOf("यप्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्विमास", "त्रिमास")
}
