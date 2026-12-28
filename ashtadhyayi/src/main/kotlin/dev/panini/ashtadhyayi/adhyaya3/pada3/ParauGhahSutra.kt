package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.84 परौ घः: परिघ. */
object ParauGhahSutra : KrtAffixSutra(
    "3.3.84", "परौ घः",
    "परि-पूर्वक हन् से करण में अप् और घ आदेश होता है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "परि" && it.root("हन्")

    override fun rootForm(ask: KrtAsk): String? = "घ्"
}
