package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.179 भुवः संज्ञान्तरयोः: विभू, प्रतिभू. */
object BhuvahSamjnantarayohSutra : KrtAffixSutra(
    "3.2.179", "भुवः संज्ञान्तरयोः",
    "संज्ञा और मध्यस्थ अर्थ में भू से क्विप् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("क्विप्"),
) {
    override fun applies(it: KrtAsk) = it.upapada == null && it.root("भू") && (it.says(SAMJNA) || it.says(ANTARA))
}
