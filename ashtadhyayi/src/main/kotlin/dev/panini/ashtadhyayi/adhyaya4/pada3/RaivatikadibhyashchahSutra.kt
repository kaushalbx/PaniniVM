package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.131 रैवतिकादिभ्यश्छः: रैवतिकीय, औदमेघीय. */
object RaivatikadibhyashchahSutra : TaddhitaAffixSutra(
    "4.3.131", "रैवतिकादिभ्यश्छः",
    "रैवतिक, स्वापिशि, क्षैमवृद्धि, गौरग्रीवि आदि से प्रकृत अर्थ में छ होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("रैवतिक", "स्वापिशि", "क्षैमवृद्धि", "गौरग्रीवि", "औदमेघि", "औदवापि", "बैजवापि")
}
