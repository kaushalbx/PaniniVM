package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.29 नित्यं संज्ञाछन्दसोः: in a name or in the Veda always: सुराज्ञी, a village; एकमूर्ध्नी. */
object NityamSamjnachandasohSutra : StriAffixSutra(
    "4.1.29", "नित्यं संज्ञाछन्दसोः",
    "संज्ञा और छन्द में उपधालोपी अन्नन्त बहुव्रीहि से नित्य ङीप् होता है।",
    "ङीप्", blocks = setOf("4.1.5", "4.1.11", "4.1.12", "4.1.13", "4.1.28"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        (state.says(DerivationalEnvironment.SAMJNA_VISHAYA) || state.says(DerivationalEnvironment.CHANDAS)) && AnaUpadhalopinoSutra.teaches(stem, state)
}
