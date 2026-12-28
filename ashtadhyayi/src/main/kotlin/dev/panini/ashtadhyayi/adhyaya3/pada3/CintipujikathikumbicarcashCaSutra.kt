package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.105 चिन्तिपूजिकथिकुम्बिचर्चश्च: चिन्ता, पूजा, कथा. */
object CintipujikathikumbicarcashCaSutra : KrtAffixSutra(
    "3.3.105", "चिन्तिपूजिकथिकुम्बिचर्चश्च",
    "चिन्त्, पूज्, कथ्, कुम्ब्, चर्च् से अङ् होता है।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("अङ्"), bars = setOf("3.3.107"),
) {
    override fun applies(it: KrtAsk) = it.root("चिन्त्", "पूज्", "कथ", "कथ्", "कुम्ब्", "चर्च्") && it.nic
}
