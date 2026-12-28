package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.79 पितुर्यच्च: पित्र्य, पैतृक. */
object PiturYacCaSutra : TaddhitaAffixSutra(
    "4.3.79", "पितुर्यच्च",
    "पितृ से तत आगत अर्थ में यत् और ठञ् होते हैं।",
    setOf(DerivationalMeaning.TATAH_AGATA), listOf("यत्", "ठञ्"), blocks = setOf("4.3.77", "4.3.78"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पितृ")
}
