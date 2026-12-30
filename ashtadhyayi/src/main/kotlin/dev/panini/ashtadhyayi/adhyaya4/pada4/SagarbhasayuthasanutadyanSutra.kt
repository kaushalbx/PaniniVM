package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.114 सगर्भसयूथसनुताद्यन्: सगर्भ्य, सयूथ्य, सनुत्य. */
object SagarbhasayuthasanutadyanSutra : TaddhitaAffixSutra(
    "4.4.114", "सगर्भसयूथसनुताद्यन्",
    "सगर्भ, सयूथ, सनुत से सूत्र के अर्थ में यन् होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("यन्"), blocks = setOf("4.4.110"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सगर्भ", "सयूथ", "सनुत") && state.says(DerivationalEnvironment.CHANDAS)
}
