package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.92 धर्मपथ्यर्थन्यायादनपेते: धर्म्य, पथ्य, अर्थ्य, न्याय्य. */
object DharmapathyarthanyayadAnapeteSutra : TaddhitaAffixSutra(
    "4.4.92", "धर्मपथ्यर्थन्यायादनपेते",
    "धर्म, पथिन्, अर्थ, न्याय से उससे अनपेत अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.ANAPETA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("धर्म", "पथिन्", "अर्थ", "न्याय")
}
