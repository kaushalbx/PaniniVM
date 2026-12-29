package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.132 पितृष्वसुश्छण्: पैतृष्वस्रीय. */
object PitrshvasushChanSutra : TaddhitaAffixSutra(
    "4.1.132", "पितृष्वसुश्छण्",
    "पितृष्वसृ से अपत्य में छण् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("छण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पितृष्वसृ")
}
