package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.50 क्रीतात् करणपूर्वात्: वस्त्रक्रीती, bought with cloth; but सुक्रीता. */
object KritatKaranapurvatSutra : StriAffixSutra(
    "4.1.50", "क्रीतात् करणपूर्वात्",
    "करण पूर्वपद वाले क्रीतान्त से ङीष् होता है।",
    "ङीष्", blocks = setOf("4.1.4"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.headIs("क्रीत") && stem.endsInA() && state.says(DerivationalEnvironment.KARANA_PURVA)
}
