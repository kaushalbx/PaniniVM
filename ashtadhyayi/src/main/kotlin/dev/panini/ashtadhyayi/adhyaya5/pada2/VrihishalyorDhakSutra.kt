package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.2 व्रीहिशाल्योर्ढक्: व्रैहेय, शालेय. */
object VrihishalyorDhakSutra : TaddhitaAffixSutra(
    "5.2.2", "व्रीहिशाल्योर्ढक्",
    "व्रीहि और शालि से क्षेत्र अर्थ में ढक् होता है।",
    setOf(DerivationalMeaning.BHAVANA_KSHETRA), listOf("ढक्"), blocks = setOf("5.2.1"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("व्रीहि", "शालि")
}
