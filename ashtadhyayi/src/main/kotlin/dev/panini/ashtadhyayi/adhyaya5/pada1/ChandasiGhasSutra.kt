package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.106 छन्दसि घस्: ऋत्विय. */
object ChandasiGhasSutra : TaddhitaAffixSutra(
    "5.1.106", "छन्दसि घस्",
    "ऋतु से सूत्र के अर्थ में घस् होता है।",
    setOf(DerivationalMeaning.PRAPTAM), listOf("घस्"), blocks = setOf("5.1.105"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ऋतु") && state.says(DerivationalEnvironment.CHANDAS)
}
