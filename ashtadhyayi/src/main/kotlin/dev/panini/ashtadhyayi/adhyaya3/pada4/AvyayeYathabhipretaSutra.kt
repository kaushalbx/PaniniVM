package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.59 अव्ययेऽयथाभिप्रेताख्याने कृञः क्त्वाणमुलौ: नीचैःकृत्याचष्टे, नीचैः कृत्वा, नीचैःकारम्; उच्चैःकारम्. */
object AvyayeYathabhipretaSutra : KrtAffixSutra(
    "3.4.59", "अव्ययेऽयथाभिप्रेताख्याने कृञः क्त्वाणमुलौ",
    "अभिप्राय के विपरीत कहने में अव्यय उपपद रहते कृ से क्त्वा और णमुल् होते हैं।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("क्त्वा", "णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.root("कृ") && it.up("नीचैस्", "उच्चैस्")
    /** By 2.2.21 and 2.2.22 with a compound (नीचैःकृत्य, by 7.1.37) and without one (नीचैः कृत्वा). */
    override fun affixesFor(ask: KrtAsk) = listOf("ल्यप्", "क्त्वा", "णमुल्")
}
