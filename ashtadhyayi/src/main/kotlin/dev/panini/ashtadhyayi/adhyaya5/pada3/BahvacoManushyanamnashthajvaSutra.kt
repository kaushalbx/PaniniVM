package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.78 बह्वचो मनुष्यनाम्नष्ठज्वा. */
object BahvacoManushyanamnashthajvaSutra : TaddhitaAffixSutra(
    "5.3.78", "बह्वचो मनुष्यनाम्नष्ठज्वा",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ठच् विकल्प से होता है।",
    setOf(DerivationalMeaning.ANUKAMPA, DerivationalMeaning.NITI), listOf("ठच्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.svaraCount() > 2 && state.says(DerivationalEnvironment.MANUSHYA_NAMAN)
}
