package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.64 अन्वच्यानुलोम्ये: अन्वग्भूयास्ते, अन्वग् भूत्वा, अन्वग्भावम्. */
object AnvacyanulomyeSutra : KrtAffixSutra(
    "3.4.64", "अन्वच्यानुलोम्ये",
    "अनुकूलता में अन्वच् उपपद रहते भू से क्त्वा और णमुल् होते हैं।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("क्त्वा", "णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.root("भू") && it.up("अन्वक्") && it.says(DerivationalEnvironment.ANULOMYA)
    /** By 2.2.21 and 2.2.22 with a compound (नीचैःकृत्य, by 7.1.37) and without one (नीचैः कृत्वा). */
    override fun affixesFor(ask: KrtAsk) = listOf("ल्यप्", "क्त्वा", "णमुल्")
}
