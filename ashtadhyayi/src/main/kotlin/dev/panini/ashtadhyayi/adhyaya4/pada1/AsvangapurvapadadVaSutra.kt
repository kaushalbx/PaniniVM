package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.53 अस्वाङ्गपूर्वपदाद्वा: सुरापीती or सुरापीता; not after बहु, नञ्, सु, a time or सुख and its like (सुखजाता). */
object AsvangapurvapadadVaSutra : StriAffixSutra(
    "4.1.53", "अस्वाङ्गपूर्वपदाद्वा",
    "अस्वाङ्ग पूर्वपद वाले अन्तोदात्त क्तान्त बहुव्रीहि से विकल्प से ङीष् होता है।",
    "ङीष्", blocks = setOf("4.1.4"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.madeWith("क्त") && stem.endsInA() && state.says(DerivationalEnvironment.BAHUVRIHI) && state.says(DerivationalEnvironment.ANTODATTA) && !state.says(DerivationalEnvironment.SVANGA) &&
            stem.purvapadaUpadesha !in setOf("बहु", "नञ्", "सु", "मास", "संवत्सर", "सुख", "दुःख")
}
