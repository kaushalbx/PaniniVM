package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.124 विकर्णकुषीतकात् काश्यपे: वैकर्णेय, कौषीतकेय, कौषीतकि. */
object VikarnakushitakatSutra : TaddhitaAffixSutra(
    "4.1.124", "विकर्णकुषीतकात् काश्यपे",
    "विकर्ण, कुषीतक से सूत्र के अर्थ में ढक् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ढक्"), blocks = setOf("4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("विकर्ण", "कुषीतक") && state.says(DerivationalEnvironment.KASHYAPA)
}
