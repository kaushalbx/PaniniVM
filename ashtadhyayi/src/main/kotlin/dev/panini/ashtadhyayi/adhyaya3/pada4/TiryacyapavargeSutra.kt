package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.60 तिर्यच्यपवर्गे: तिर्यक्कृत्य गतः, तिर्यक् कृत्वा, तिर्यक्कारम्. */
object TiryacyapavargeSutra : KrtAffixSutra(
    "3.4.60", "तिर्यच्यपवर्गे",
    "समाप्ति में तिर्यच् उपपद रहते कृ से क्त्वा और णमुल् होते हैं।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("क्त्वा", "णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.root("कृ") && it.up("तिर्यक्") && it.says(DerivationalEnvironment.APAVARGA)
    /** By 2.2.21 and 2.2.22 with a compound (नीचैःकृत्य, by 7.1.37) and without one (नीचैः कृत्वा). */
    override fun affixesFor(ask: KrtAsk) = listOf("ल्यप्", "क्त्वा", "णमुल्")
}
