package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.102 वह्यं करणम्: वहत्यनेन वह्यं शकटम्; otherwise वाह्यम्. */
object VahyamKaranamSutra : KrtAffixSutra(
    "3.1.102", "वह्यं करणम्",
    "करण अर्थ में वह् से यत् होता है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA),
    affixes = listOf("यत्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.root("वह्") && !it.nic && it.pres.isEmpty() && !it.says(DerivationalEnvironment.SAMJNA)
}
