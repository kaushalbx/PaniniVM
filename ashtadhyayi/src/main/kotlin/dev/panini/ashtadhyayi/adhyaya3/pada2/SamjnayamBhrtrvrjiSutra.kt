package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.46 संज्ञायां भृतॄवृजिधारिसहितपिदमः: विश्वम्भर, रथन्तर, शत्रुञ्जय. */
object SamjnayamBhrtrvrjiSutra : KrtAffixSutra(
    "3.2.46", "संज्ञायां भृतॄवृजिधारिसहितपिदमः",
    "संज्ञा में भृ, तॄ, वृ, जि, धारि, सह्, तप्, दम् से खच् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खच्"),
) {
    override fun applies(it: KrtAsk) = it.upapada != null && it.says(SAMJNA) && !it.up("शम्") && (it.root("भृ", "तॄ", "वृ", "जि", "सह्", "तप्", "दम्") || it.root("धृ") && it.nic)
}
