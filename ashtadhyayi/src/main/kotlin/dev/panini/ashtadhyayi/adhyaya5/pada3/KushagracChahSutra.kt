package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.105 कुशाग्राच्छः: कुशाग्रीय, a mind sharp as the tip of the grass. */
object KushagracChahSutra : TaddhitaAffixSutra(
    "5.3.105", "कुशाग्राच्छः",
    "कुशाग्र से उसके समान के अर्थ में छ होता है।",
    setOf(DerivationalMeaning.IVARTHA), listOf("छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कुशाग्र")
}
