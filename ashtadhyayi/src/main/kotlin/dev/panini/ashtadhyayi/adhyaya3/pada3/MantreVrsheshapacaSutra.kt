package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.96 मन्त्रे वृषेषपचमनविदभूवीरा उदात्तः: वृष्टि, इष्टि, पक्ति, मति, भूति, वीति, राति, with the accent on the affix. */
object MantreVrsheshapacaSutra : KrtAffixSutra(
    "3.3.96", "मन्त्रे वृषेषपचमनविदभूवीरा उदात्तः",
    "मन्त्र में वृष्, इष्, पच्, मन्, विद्, भू, वी, रा से उदात्त क्तिन् होता है।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("क्तिन्"), bars = setOf("3.3.95", "3.3.101"),
) {
    override fun applies(it: KrtAsk) = it.says(MANTRA) && !it.nic && it.root("वृष्", "इष्", "पच्", "मन्", "विद्", "भू", "वी", "रा")
}
