package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.25 पक्षात्तिः: पक्षति, the first day of the fortnight. */
object PakshatTihSutra : TaddhitaAffixSutra(
    "5.2.25", "पक्षात्तिः",
    "पक्ष से मूल के अर्थ में ति होता है।",
    setOf(DerivationalMeaning.MULA), listOf("ति"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पक्ष")
}
