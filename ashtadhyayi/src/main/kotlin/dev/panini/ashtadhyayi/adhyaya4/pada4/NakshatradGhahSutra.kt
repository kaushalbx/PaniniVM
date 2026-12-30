package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.141 नक्षत्राद् घः: नक्षत्रिय. */
object NakshatradGhahSutra : TaddhitaAffixSutra(
    "4.4.141", "नक्षत्राद् घः",
    "नक्षत्र से सूत्र के अर्थ में घ होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("घ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("नक्षत्र") && state.says(DerivationalEnvironment.CHANDAS)
}
