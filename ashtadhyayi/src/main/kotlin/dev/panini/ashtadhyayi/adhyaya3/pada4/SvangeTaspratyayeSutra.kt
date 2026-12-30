package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.61 स्वाङ्गे तस्प्रत्यये कृभ्वोः: मुखतःकृत्य गतः, मुखतः कृत्वा, मुखतःकारम्; मुखतोभूय, मुखतो भूत्वा, मुखतोभावम्. */
object SvangeTaspratyayeSutra : KrtAffixSutra(
    "3.4.61", "स्वाङ्गे तस्प्रत्यये कृभ्वोः",
    "तस्-प्रत्ययान्त स्वाङ्ग उपपद रहते कृ और भू से क्त्वा और णमुल् होते हैं।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("क्त्वा", "णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.root("कृ", "भू") && it.upapada?.endsWith("तस्") == true && it.says(DerivationalEnvironment.SVANGA)
    /** By 2.2.21 and 2.2.22 with a compound (नीचैःकृत्य, by 7.1.37) and without one (नीचैः कृत्वा). */
    override fun affixesFor(ask: KrtAsk) = listOf("ल्यप्", "क्त्वा", "णमुल्")
}
