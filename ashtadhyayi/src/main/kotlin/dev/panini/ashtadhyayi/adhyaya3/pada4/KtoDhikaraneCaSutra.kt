package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.76 क्तोऽधिकरणे च ध्रौव्यगतिप्रत्यवसानार्थेभ्यः: इदमेषामासितम्, इदमेषां यातम्, इदमेषां भुक्तम्. */
object KtoDhikaraneCaSutra : KrtAffixSutra(
    "3.4.76", "क्तोऽधिकरणे च ध्रौव्यगतिप्रत्यवसानार्थेभ्यः",
    "अकर्मक, गत्यर्थक और भोजनार्थक धातुओं से अधिकरण में भी क्त होता है।",
    senses = setOf(DerivationalMeaning.ADHIKARANA_ARTHA),
    affixes = listOf("क्त"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.affix == "क्त" && it.upapada == null
}
