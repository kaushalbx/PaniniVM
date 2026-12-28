package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.49 उदि श्रयतियौतिपूद्रुवः: उच्छ्राय, उद्याव, उत्पाव. */
object UdiShrayatiyautipudruvahSutra : KrtAffixSutra(
    "3.3.49", "उदि श्रयतियौतिपूद्रुवः",
    "उद्-पूर्वक श्रि, यु, पू, द्रु से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), bars = setOf("3.3.56"),
) {
    override fun applies(it: KrtAsk) = it.pre == "उद्" && it.root("श्रि", "यु", "पू", "द्रु")
}
