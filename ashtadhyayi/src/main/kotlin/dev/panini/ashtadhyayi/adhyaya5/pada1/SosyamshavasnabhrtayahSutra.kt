package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.56 सोऽस्यांशवस्नभृतयः: पञ्चक, साहस्र. */
object SosyamshavasnabhrtayahSutra : TaddhitaAffixSutra(
    "5.1.56", "सोऽस्यांशवस्नभृतयः",
    "सब शब्दों से सूत्र के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.AMSHA_VASNA), listOf("ठक्"), general = true,
) {

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.isIn("गोपुच्छ") || stem.isSankhya() || state.says(DerivationalEnvironment.PARIMANA_VACANA)) "ठञ्" else "ठक्")
}
