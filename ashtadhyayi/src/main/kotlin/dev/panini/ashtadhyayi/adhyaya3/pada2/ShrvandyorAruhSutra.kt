package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.173 शॄवन्द्योरारुः: वन्दारु. */
object ShrvandyorAruhSutra : KrtAffixSutra(
    "3.2.173", "शॄवन्द्योरारुः",
    "शॄ और वन्द् से शील अर्थ में आरु होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("आरु"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("शॄ", "वन्द्")
}
