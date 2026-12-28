package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.3.43 कर्मव्यतिहारे णच् स्त्रियाम्: व्यावक्रोशी, with अञ् by 5.4.14 and ङीप् by 4.1.15. */
object KarmavyatihareNacSutra : KrtAffixSutra(
    "3.3.43", "कर्मव्यतिहारे णच् स्त्रियाम्",
    "परस्पर क्रिया में स्त्रीलिङ्ग में णच् होता है।",
    senses = setOf(DerivationalMeaning.KARMA_VYATIHARA),
    affixes = listOf("णच्"),
) {
    override fun applies(it: KrtAsk) = true
}
