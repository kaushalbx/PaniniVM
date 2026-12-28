package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.37 तेन क्रीतम्: नैष्किक, प्रास्थिक, साप्ततिक. */
object TenaKritamSutra : TaddhitaAffixSutra(
    "5.1.37", "तेन क्रीतम्",
    "तृतीयान्त से उससे क्रीत अर्थ में ठक् या ठञ् होता है।",
    setOf(DerivationalMeaning.KRITA), listOf("ठक्"), general = true,
) {
    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.isIn("गोपुच्छ") || stem.isSankhya() || state.says(DerivationalEnvironment.PARIMANA_VACANA)) "ठञ्" else "ठक्")
}
