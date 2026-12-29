package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.19 अश्वस्यैकाहगमः: आश्वीन, a day's ride. */
object AshvasyaikahagamahSutra : TaddhitaAffixSutra(
    "5.2.19", "अश्वस्यैकाहगमः",
    "अश्व से एक दिन के मार्ग के अर्थ में खञ् होता है।",
    setOf(DerivationalMeaning.EKAHAGAMA), listOf("खञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अश्व")
}
