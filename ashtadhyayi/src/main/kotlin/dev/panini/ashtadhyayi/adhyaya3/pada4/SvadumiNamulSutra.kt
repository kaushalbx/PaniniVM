package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.26 स्वादुमि णमुल्: स्वादुंकारं भुङ्क्ते, संपन्नंकारम्, लवणंकारम्. The upapada ends in म्. */
object SvadumiNamulSutra : KrtAffixSutra(
    "3.4.26", "स्वादुमि णमुल्",
    "स्वादु अर्थ वाले शब्द उपपद रहते कृ से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.root("कृ") && it.up("स्वादु", "सम्पन्न", "संपन्न", "लवण")
    override fun upapadaForm(ask: KrtAsk) = ask.upapada + "म्"
}
