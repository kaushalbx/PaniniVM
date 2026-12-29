package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.143 स्वसुश्छः: स्वस्रीय. */
object SvasushChahSutra : TaddhitaAffixSutra(
    "4.1.143", "स्वसुश्छः",
    "स्वसृ से अपत्य में छ होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("स्वसृ")
}
