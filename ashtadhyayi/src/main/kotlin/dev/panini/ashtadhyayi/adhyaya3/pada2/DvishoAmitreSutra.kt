package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.131 द्विषोऽमित्रे: द्विषत्. */
object DvishoAmitreSutra : KrtAffixSutra(
    "3.2.131", "द्विषोऽमित्रे",
    "शत्रु अर्थ में द्विष् से शतृ होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("शतृँ"),
) {
    override fun applies(it: KrtAsk) = it.says(AMITRA) && it.root("द्विष्")
}
