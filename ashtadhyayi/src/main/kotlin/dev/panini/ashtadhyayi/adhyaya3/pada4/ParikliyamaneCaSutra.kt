package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.55 परिक्लिश्यमाने च: उरःप्रतिपेषं युध्यन्ते, शिरःपेषम्. */
object ParikliyamaneCaSutra : KrtAffixSutra(
    "3.4.55", "परिक्लिश्यमाने च",
    "पूरी तरह पीड़ित स्वाङ्ग कर्म उपपद रहते धातु से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("उरस्", "शिरस्") && it.root("पिष्")
}
