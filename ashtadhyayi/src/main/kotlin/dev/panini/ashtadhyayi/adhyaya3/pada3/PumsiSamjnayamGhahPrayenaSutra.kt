package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.118 पुंसि संज्ञायां घः प्रायेण: आकर, आलय. */
object PumsiSamjnayamGhahPrayenaSutra : KrtAffixSutra(
    "3.3.118", "पुंसि संज्ञायां घः प्रायेण",
    "पुंलिङ्ग संज्ञा में करण और अधिकरण में घ होता है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA, DerivationalMeaning.ADHIKARANA_ARTHA),
    affixes = listOf("घ"),
) {
    override fun applies(it: KrtAsk) = it.says(SAMJNA) && !it.endsInHal
}
