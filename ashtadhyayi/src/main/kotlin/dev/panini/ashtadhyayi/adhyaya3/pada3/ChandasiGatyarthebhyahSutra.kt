package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.129 छन्दसि गत्यर्थेभ्यः: सूपसदन. */
object ChandasiGatyarthebhyahSutra : KrtAffixSutra(
    "3.3.129", "छन्दसि गत्यर्थेभ्यः",
    "छन्द में ईषत्, दुस्, सु रहते गत्यर्थक धातु से युच् होता है।",
    senses = setOf(DerivationalMeaning.KRCCHRAKRCCHRA),
    affixes = listOf("युच्"),
) {
    override fun applies(it: KrtAsk) = it.says(CHANDAS) && it.pres.firstOrNull() in setOf("दुस्", "सु") && it.root("सद्", "गम्", "या", "इ")
}
