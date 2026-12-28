package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.165 जागर्तेरूकः: जागरूक. */
object JagarterUkahSutra : KrtAffixSutra(
    "3.2.165", "जागर्तेरूकः",
    "जागृ से शील अर्थ में ऊक होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("ऊक"),
) {
    override fun applies(it: KrtAsk) = it.root("जागृ")
}
