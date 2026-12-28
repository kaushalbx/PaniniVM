package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.65 क्वणो वीणायां च: निक्वाण, क्वाण. */
object KvanoVinayamCaSutra : KrtAffixSutra(
    "3.3.65", "क्वणो वीणायां च",
    "नि-पूर्वक और उपसर्ग-रहित क्वण् से विकल्प से अप् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = (it.pres.isEmpty() || it.pre == "नि") && it.root("क्वण्")
}
