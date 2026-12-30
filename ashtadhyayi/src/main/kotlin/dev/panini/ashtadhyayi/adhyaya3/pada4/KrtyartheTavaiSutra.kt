package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.14 कृत्यार्थे तवैकेन्केन्यत्वनः: अन्वेतवै, नावगाहे, दिदृक्षेण्यः, शुश्रूषेण्यः, कर्त्वं हविः. */
object KrtyartheTavaiSutra : KrtAffixSutra(
    "3.4.14", "कृत्यार्थे तवैकेन्केन्यत्वनः",
    "वेद में कृत्य के अर्थ में तवै, केन्, केन्य, त्वन् होते हैं।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("तवै", "केन्", "केन्य", "त्वन्"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.CHANDAS) && it.affix in affixes
    override val takesSanadi get() = true

    override fun affixesFor(ask: KrtAsk) = listOfNotNull(ask.affix)
}
