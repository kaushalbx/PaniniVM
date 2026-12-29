package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.145 व्यन् सपत्ने: भ्रातृव्य, a rival; no child is meant. It differs from 4.1.144 in accent. */
object VyanSapatneSutra : TaddhitaAffixSutra(
    "4.1.145", "व्यन् सपत्ने",
    "भ्रातृ से शत्रु अर्थ में व्यन् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("व्यन्"), blocks = setOf("4.1.144"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("भ्रातृ") && state.says(DerivationalEnvironment.AMITRA)
}
