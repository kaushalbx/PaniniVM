package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.19 निर्वृत्तेऽक्षद्यूतादिभ्यः: आक्षद्यूतिक, जाङ्घाप्रहृतिक. */
object NirvrttekshadyutadibhyahSutra : TaddhitaAffixSutra(
    "4.4.19", "निर्वृत्तेऽक्षद्यूतादिभ्यः",
    "अक्षद्यूत, जानुप्रहृत, जङ्घाप्रहृत, पादस्वेदन आदि से प्रकृत अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.NIRVRTTA), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अक्षद्यूत", "जानुप्रहृत", "जङ्घाप्रहृत", "पादस्वेदन", "कण्टकमर्दन", "गतानुगत")
}
