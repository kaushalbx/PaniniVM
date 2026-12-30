package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.36 पूतक्रतोरै च: पूतक्रतायी, the wife of पूतक्रतु. */
object PutakratorAiCaSutra : StriAffixSutra(
    "4.1.36", "पूतक्रतोरै च",
    "पूतक्रतु से पुंयोग में ङीप् होता है और अन्त्य को ऐ।",
    "ङीप्",
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.isIn("पूतक्रतु") && state.says(DerivationalEnvironment.PUMYOGA)

    override fun shape(state: DerivationState, stem: DerivationTerm) = state.finalBecomes(stem, Svara.AI)
}
