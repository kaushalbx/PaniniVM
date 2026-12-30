package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.40 अन्यतो ङीष्: सारङ्गी, कल्माषी, शबली; कृष्ण and कपिल end in an acute, so कृष्णा, कपिला. */
object AnyatoNishSutra : StriAffixSutra(
    "4.1.40", "अन्यतो ङीष्",
    "तकारोपध से भिन्न अनुदात्तान्त वर्णवाची से ङीष् होता है।",
    "ङीष्", blocks = setOf("4.1.4"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.VARNA_VACANA) && stem.endsInA() && state.says(DerivationalEnvironment.ANUDATTANTA) && stem.upadha() != Vyanjana.TA
}
