package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.28 यथातथयोरसूयाप्रतिवचने: यथाकारमहं भोक्ष्ये तथाकारमहं भोक्ष्ये किं तवानेन. */
object YathatathayorAsuyaSutra : KrtAffixSutra(
    "3.4.28", "यथातथयोरसूयाप्रतिवचने",
    "चिढ़कर दिये उत्तर में यथा, तथा उपपद रहते कृ से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.root("कृ") && it.up("यथा", "तथा") && it.says(DerivationalEnvironment.ASUYA)
}
