package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.46 शदन्तविंशतेश्च: त्रिंशं शतम्, विंशं शतम्. */
object ShadantavimshateshCaSutra : TaddhitaAffixSutra(
    "5.2.46", "शदन्तविंशतेश्च",
    "शत् अन्त वाले और विंशति से, इतना इसमें अधिक है इस अर्थ में, ड होता है।",
    setOf(DerivationalMeaning.ADHIKA_ASMIN), listOf("ड"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("विंशति", "त्रिंशत्", "चत्वारिंशत्", "पञ्चाशत्") || stem.endsWith("विंशति") || stem.endsWith("शत्")
}
