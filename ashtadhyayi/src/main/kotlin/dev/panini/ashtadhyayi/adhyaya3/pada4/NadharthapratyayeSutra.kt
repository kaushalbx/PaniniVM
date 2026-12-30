package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.62 नाधार्थप्रत्यये च्व्यर्थे: नानाकृत्य गतः, नाना कृत्वा, नानाकारम्; विनाभूय, द्विधाकृत्य, द्वैधंकारम्. */
object NadharthapratyayeSutra : KrtAffixSutra(
    "3.4.62", "नाधार्थप्रत्यये च्व्यर्थे",
    "च्वि के अर्थ में ना और धा अर्थ के प्रत्ययान्त उपपद रहते कृ और भू से क्त्वा और णमुल् होते हैं।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("क्त्वा", "णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.root("कृ", "भू") && it.up("नाना", "विना", "द्विधा", "त्रिधा", "द्वेधा", "द्वैधम्", "एकधा") && it.says(DerivationalEnvironment.CVYARTHA)
    /** By 2.2.21 and 2.2.22 with a compound (नीचैःकृत्य, by 7.1.37) and without one (नीचैः कृत्वा). */
    override fun affixesFor(ask: KrtAsk) = listOf("ल्यप्", "क्त्वा", "णमुल्")
}
