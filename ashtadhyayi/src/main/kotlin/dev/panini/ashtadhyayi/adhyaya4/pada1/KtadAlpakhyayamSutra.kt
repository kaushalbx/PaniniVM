package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.51 क्तादल्पाख्यायाम्: अभ्रविलिप्ती, a sky with little cloud; सूपविलिप्ती. */
object KtadAlpakhyayamSutra : StriAffixSutra(
    "4.1.51", "क्तादल्पाख्यायाम्",
    "करणपूर्व क्तान्त से अल्प अर्थ में ङीष् होता है।",
    "ङीष्", blocks = setOf("4.1.4"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.madeWith("क्त") && stem.endsInA() && state.says(DerivationalEnvironment.KARANA_PURVA) && state.says(DerivationalEnvironment.ALPA_AKHYA)
}
