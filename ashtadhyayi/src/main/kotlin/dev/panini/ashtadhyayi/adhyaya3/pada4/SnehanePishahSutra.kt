package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.38 स्नेहने पिषः: उदपेषं पिनष्टि, तैलपेषं पिनष्टि. उदक is उद by 6.3.58. */
object SnehanePishahSutra : KrtAffixSutra(
    "3.4.38", "स्नेहने पिषः",
    "स्नेह-द्रव्य करण उपपद रहते पिष् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.karana && it.root("पिष्")
    override fun upapadaForm(ask: KrtAsk) = if (ask.up("उदक")) "उद" else null
}
