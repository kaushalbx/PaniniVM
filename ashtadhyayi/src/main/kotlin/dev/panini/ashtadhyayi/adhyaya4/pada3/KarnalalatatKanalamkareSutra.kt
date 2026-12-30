package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.65 कर्णललाटात् कनलंकारे: कर्णक, ललाटक. */
object KarnalalatatKanalamkareSutra : TaddhitaAffixSutra(
    "4.3.65", "कर्णललाटात् कनलंकारे",
    "कर्ण, ललाट से सूत्र के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("कन्"), blocks = setOf("4.3.55"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कर्ण", "ललाट") && state.says(DerivationalEnvironment.ALANKARA)
}
