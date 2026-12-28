package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.174 भियः क्रुक्लुकनौ: भीरुक. */
object BhiyahKruklukanauSutra : KrtAffixSutra(
    "3.2.174", "भियः क्रुक्लुकनौ",
    "भी से शील अर्थ में क्रु और क्लुकन् (और वार्त्तिक से क्रुकन्) होते हैं।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("क्रु", "क्लुकन्", "क्रुकन्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("भी")
}
