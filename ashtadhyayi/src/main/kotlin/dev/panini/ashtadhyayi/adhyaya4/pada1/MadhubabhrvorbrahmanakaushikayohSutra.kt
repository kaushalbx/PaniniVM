package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.106 मधुबभ्र्वोर्ब्राह्मणकौशिकयोः: माधव्य, बाभ्रव्य, माधव. */
object MadhubabhrvorbrahmanakaushikayohSutra : TaddhitaAffixSutra(
    "4.1.106", "मधुबभ्र्वोर्ब्राह्मणकौशिकयोः",
    "मधु, बभ्रु से सूत्र के अर्थ में यञ् होता है।",
    setOf(DerivationalMeaning.GOTRA), listOf("यञ्"), blocks = setOf("4.1.92", "4.1.105"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मधु", "बभ्रु") && state.says(DerivationalEnvironment.GOTRA_VISHESHA)
}
