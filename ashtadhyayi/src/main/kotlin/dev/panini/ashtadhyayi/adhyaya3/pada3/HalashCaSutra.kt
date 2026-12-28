package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.121 हलश्च: लेख, वेद, वेष्ट. */
object HalashCaSutra : KrtAffixSutra(
    "3.3.121", "हलश्च",
    "हलन्त धातु से पुंलिङ्ग संज्ञा में करण और अधिकरण में घञ् होता है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA, DerivationalMeaning.ADHIKARANA_ARTHA),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.says(SAMJNA) && it.endsInHal
}
