package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.9 तुमर्थे सेसेनसेअसेन्क्सेकसेनध्यैअध्यैन्कध्यैकध्यैन्शध्यैशध्यैन्तवैतवेङ्तवेनः: वक्षे रायः, जीवसे, प्रेषे, श्रियसे, उपाचरध्यै, आहुवध्यै, पिबध्यै, पातवै, सूतवे, गन्तवे. Usage has one or another, so the affix is stated. */
object TumartheSesenSutra : KrtAffixSutra(
    "3.4.9", "तुमर्थे सेसेनसेअसेन्क्सेकसेनध्यैअध्यैन्कध्यैकध्यैन्शध्यैशध्यैन्तवैतवेङ्तवेनः",
    "वेद में तुमुन् के अर्थ में से आदि पन्द्रह प्रत्यय होते हैं।",
    senses = setOf(DerivationalMeaning.TUMARTHA),
    affixes = listOf("से", "सेन्", "असे", "असेन्", "क्से", "कसेन्", "अध्यै", "अध्यैन्", "कध्यै", "कध्यैन्", "शध्यै", "शध्यैन्", "तवै", "तवेङ्", "तवेन्"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.CHANDAS) && it.affix in affixes
    override fun affixesFor(ask: KrtAsk) = listOfNotNull(ask.affix)
}
