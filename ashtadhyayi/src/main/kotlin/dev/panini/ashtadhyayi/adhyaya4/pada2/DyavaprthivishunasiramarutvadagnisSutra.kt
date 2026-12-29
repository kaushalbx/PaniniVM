package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.32 द्यावापृथिवीशुनासीरमरुत्वदग्नीषोमवास्तोष्पतिगृहमेधाच्छ च: द्यावापृथिवीय, द्यावापृथिव्य, शुनासीरीय, शुनासीर्य, मरुत्वतीय, मरुत्वत्य. */
object DyavaprthivishunasiramarutvadagnisSutra : TaddhitaAffixSutra(
    "4.2.32", "द्यावापृथिवीशुनासीरमरुत्वदग्नीषोमवास्तोष्पतिगृहमेधाच्छ च",
    "द्यावापृथिवी, शुनासीर, मरुत्वत्, अग्नीषोम आदि से प्रकृत अर्थ में छ और यत् होता है।",
    setOf(DerivationalMeaning.DEVATA), listOf("छ", "यत्"), blocks = setOf("4.1.85"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्यावापृथिवी", "शुनासीर", "मरुत्वत्", "अग्नीषोम", "वास्तोष्पति", "गृहमेध")
}
