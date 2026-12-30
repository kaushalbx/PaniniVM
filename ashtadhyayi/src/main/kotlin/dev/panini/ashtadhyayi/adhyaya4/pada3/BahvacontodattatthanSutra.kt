package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Only of what is explained (व्याख्यातव्यनाम्नः), so a village is left to 4.2.109. 4.3.67 बह्वचोऽन्तोदात्ताट्ठञ्: षात्वणत्विक, नातानतिक. */
object BahvacontodattatthanSutra : TaddhitaAffixSutra(
    "4.3.67", "बह्वचोऽन्तोदात्ताट्ठञ्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.VYAKHYANA), listOf("ठञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.svaraCount() > 2 && state.says(DerivationalEnvironment.ANTODATTA)
}
