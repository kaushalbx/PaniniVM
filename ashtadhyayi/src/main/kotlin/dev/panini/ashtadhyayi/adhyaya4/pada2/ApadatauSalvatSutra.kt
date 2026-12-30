package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.135 अपदातौ साल्वात्: साल्वक, साल्व. */
object ApadatauSalvatSutra : TaddhitaAffixSutra(
    "4.2.135", "अपदातौ साल्वात्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में वुञ् होता है।",
    TaddhitaArtha.shaishika, listOf("वुञ्"), blocks = setOf("4.2.133", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("साल्व") && state.says(DerivationalEnvironment.MANUSHYA) && !state.says(DerivationalEnvironment.PADATI)
}
