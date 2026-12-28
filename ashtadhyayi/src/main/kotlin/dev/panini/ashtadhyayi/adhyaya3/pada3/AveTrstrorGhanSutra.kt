package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.120 अवे तॄस्त्रोर्घञ्: अवतार, अवस्तार. */
object AveTrstrorGhanSutra : KrtAffixSutra(
    "3.3.120", "अवे तॄस्त्रोर्घञ्",
    "अव-पूर्वक तॄ, स्तॄ से करण और अधिकरण में घञ् होता है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA, DerivationalMeaning.ADHIKARANA_ARTHA),
    affixes = listOf("घञ्"), bars = setOf("3.3.118"),
) {
    override fun applies(it: KrtAsk) = it.pre == "अव" && it.root("तॄ", "स्तॄ")
}
