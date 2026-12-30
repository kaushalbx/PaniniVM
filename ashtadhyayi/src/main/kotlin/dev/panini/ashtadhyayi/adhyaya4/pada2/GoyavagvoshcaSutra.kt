package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.136 गोयवाग्वोश्च: साल्वक. */
object GoyavagvoshcaSutra : TaddhitaAffixSutra(
    "4.2.136", "गोयवाग्वोश्च",
    "साल्व से सूत्र के अर्थ में वुञ् होता है।",
    TaddhitaArtha.shaishika, listOf("वुञ्"), blocks = setOf("4.2.133", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("साल्व") && state.says(DerivationalEnvironment.GO_YAVAGU)
}
