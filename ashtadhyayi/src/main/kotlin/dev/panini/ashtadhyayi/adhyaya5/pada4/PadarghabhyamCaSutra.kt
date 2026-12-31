package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 5.4.25 पादार्घाभ्यां च: पाद्य, अर्घ्य.
 *
 * Vārttikas: `BhagarupanamabhyoDheyahVartika`, `NashCaPuranePratVartika`, `NavasyaNuVartika`.
 */
object PadarghabhyamCaSutra : TaddhitaAffixSutra(
    "5.4.25", "पादार्घाभ्यां च",
    "पाद और अर्घ से, उसके लिए इस अर्थ में, यत् होता है।",
    setOf(DerivationalMeaning.TADARTHYA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पाद", "अर्घ")
}
