package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.2.135: पोतृ, the priest who purifies. */
object TrnvidhavRtvikshuVartika : KrtAffixSutra(
    "vartika:3.2.135:trnvidhav-rtvikshu", "तृन्विधावृत्विक्षु चानुपसर्गस्य",
    "ऋत्विज् के नाम में बिना उपसर्ग के धातु से तृन् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("तृन्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.root("पू") && it.id?.startsWith("09.") == true && it.pres.isEmpty() && it.upapada == null

    override fun readyForm(ask: KrtAsk): String? = "पोतृ"
}
