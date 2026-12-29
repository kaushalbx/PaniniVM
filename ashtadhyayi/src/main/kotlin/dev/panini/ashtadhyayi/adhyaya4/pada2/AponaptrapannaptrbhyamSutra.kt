package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.27 अपोनप्त्रपान्नप्तृभ्यां घः: अपोनप्त्रिय, अपांनप्त्रिय. */
object AponaptrapannaptrbhyamSutra : TaddhitaAffixSutra(
    "4.2.27", "अपोनप्त्रपान्नप्तृभ्यां घः",
    "अपोनप्तृ, अपांनप्तृ से प्रकृत अर्थ में घ होता है।",
    setOf(DerivationalMeaning.DEVATA), listOf("घ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अपोनप्तृ", "अपांनप्तृ")
}
