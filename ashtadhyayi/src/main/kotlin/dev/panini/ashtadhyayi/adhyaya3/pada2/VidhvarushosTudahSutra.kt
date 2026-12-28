package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.35 विध्वरुषोस्तुदः: विधुन्तुद, अरुन्तुद. */
object VidhvarushosTudahSutra : KrtAffixSutra(
    "3.2.35", "विध्वरुषोस्तुदः",
    "विधु और अरुस् उपपद रहते तुद् से खश् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खश्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("तुद्") && it.up("विधु", "अरुस्")
}
