package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.144 भ्रातुर्व्यच्च: भ्रातृव्य, भ्रात्रीय. */
object BhraturVyacCaSutra : TaddhitaAffixSutra(
    "4.1.144", "भ्रातुर्व्यच्च",
    "भ्रातृ से अपत्य में व्यत् और छ होते हैं।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("व्यत्", "छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("भ्रातृ")
}
