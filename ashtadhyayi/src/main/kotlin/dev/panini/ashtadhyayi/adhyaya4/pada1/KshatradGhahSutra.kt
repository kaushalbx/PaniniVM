package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.138 क्षत्राद् घः: क्षत्रिय, of the class; any other child is क्षात्रि. */
object KshatradGhahSutra : TaddhitaAffixSutra(
    "4.1.138", "क्षत्राद् घः",
    "क्षत्र से जाति में घ होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("घ"), blocks = setOf("4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("क्षत्र") && state.says(DerivationalEnvironment.JATI)
}
