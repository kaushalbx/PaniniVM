package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.112 पूगाञ्ञ्योऽग्रामणीपूर्वात्: लौहध्वज्य, शैब्य, चातक्य. */
object PugannyogramanipurvatSutra : TaddhitaAffixSutra(
    "5.3.112", "पूगाञ्ञ्योऽग्रामणीपूर्वात्",
    "सब शब्दों से सूत्र के अर्थ में ञ्य होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("ञ्य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = true && state.says(DerivationalEnvironment.PUGA)
}
