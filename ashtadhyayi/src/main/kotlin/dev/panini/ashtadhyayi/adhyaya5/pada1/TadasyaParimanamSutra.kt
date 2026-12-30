package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.57 तदस्य परिमाणम्: प्रास्थिक, द्रौणिक, शत्य, शतिक. */
object TadasyaParimanamSutra : TaddhitaAffixSutra(
    "5.1.57", "तदस्य परिमाणम्",
    "सब शब्दों से सूत्र के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.ASYA_PARIMANA), listOf("ठक्"), general = true,
) {

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.isIn("गोपुच्छ") || stem.isSankhya() || state.says(DerivationalEnvironment.PARIMANA_VACANA)) "ठञ्" else "ठक्")
}
