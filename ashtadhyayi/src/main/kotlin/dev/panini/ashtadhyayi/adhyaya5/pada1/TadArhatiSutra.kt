package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.63 तदर्हति: श्वैतच्छत्रिक, वास्त्रयुग्मिक. */
object TadArhatiSutra : TaddhitaAffixSutra(
    "5.1.63", "तदर्हति",
    "द्वितीयान्त से उसके योग्य है अर्थ में ठक् या ठञ् होता है।",
    setOf(DerivationalMeaning.ARHATI), listOf("ठक्"), general = true,
) {
    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.isIn("गोपुच्छ") || stem.isSankhya() || state.says(DerivationalEnvironment.PARIMANA_VACANA)) "ठञ्" else "ठक्")
}
