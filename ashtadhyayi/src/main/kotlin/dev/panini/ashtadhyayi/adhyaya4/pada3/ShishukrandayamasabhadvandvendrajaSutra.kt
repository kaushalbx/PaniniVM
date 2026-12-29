package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.88 शिशुक्रन्दयमसभद्वन्द्वेन्द्रजननादिभ्यश्छः: शिशुक्रन्दीय, यमसभीय, इन्द्रजननीय, श्येनकपोतीय. */
object ShishukrandayamasabhadvandvendrajaSutra : TaddhitaAffixSutra(
    "4.3.88", "शिशुक्रन्दयमसभद्वन्द्वेन्द्रजननादिभ्यश्छः",
    "शिशुक्रन्द, यमसभ, इन्द्रजनन, अग्निकाश्यप आदि से प्रकृत अर्थ में छ होता है।",
    setOf(DerivationalMeaning.ADHIKRTYA_KRTA), listOf("छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शिशुक्रन्द", "यमसभ", "इन्द्रजनन", "अग्निकाश्यप", "श्येनकपोत")
}
