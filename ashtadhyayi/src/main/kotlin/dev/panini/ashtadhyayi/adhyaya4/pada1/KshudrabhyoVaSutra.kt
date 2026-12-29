package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.131 क्षुद्राभ्यो वा: काणेर, काणेय, दासेर, दासेय. */
object KshudrabhyoVaSutra : TaddhitaAffixSutra(
    "4.1.131", "क्षुद्राभ्यो वा",
    "काणा, दासी से प्रकृत अर्थ में ढ्रक् विकल्प से होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ढ्रक्"), vibhasha = true, blocks = setOf("4.1.120"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("काणा", "दासी")
}
