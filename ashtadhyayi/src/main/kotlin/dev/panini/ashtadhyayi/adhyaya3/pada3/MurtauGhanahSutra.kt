package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.77 मूर्तौ घनः: घन, अभ्रघन. */
object MurtauGhanahSutra : KrtAffixSutra(
    "3.3.77", "मूर्तौ घनः",
    "कठोरता में हन् से अप् और घन आदेश होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.root("हन्") && it.says(MURTI)

    override fun rootForm(ask: KrtAsk): String? = "घन्"
}
