package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.8 विभाषाञ्चेरदिक्स्त्रियाम्: प्राचीन, अर्वाचीन. */
object VibhashanceradikstriyamSutra : TaddhitaAffixSutra(
    "5.4.8", "विभाषाञ्चेरदिक्स्त्रियाम्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ख विकल्प से होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("ख"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.varnas.last() == dev.panini.shiksha.Vyanjana.CA && stem.isIn("प्राच्", "अर्वाच्", "अवाच्", "प्रत्यच्", "उदच्", "अन्वच्", "सम्यच्", "तिर्यच्")
}
