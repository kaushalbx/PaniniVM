package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.82 करणेऽयोविद्रुषु: अयोघन, विघन, द्रुघन. */
object KaraneAyovidrushuSutra : KrtAffixSutra(
    "3.3.82", "करणेऽयोविद्रुषु",
    "अयस्, वि, द्रु उपपद रहते करण में हन् से अप् और घन आदेश होता है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.root("हन्") && (it.up("अयस्", "द्रु") || it.pre == "वि")

    override fun rootForm(ask: KrtAsk): String? = "घन्"
}
