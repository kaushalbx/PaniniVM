package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.33 पत्युर्नो यज्ञसंयोगे: पत्नी, she who shares in the sacrifice. */
object PatyurNoYajnasamyogeSutra : StriAffixSutra(
    "4.1.33", "पत्युर्नो यज्ञसंयोगे",
    "यज्ञसंयोग में पति के अन्त्य को न् होता है और ङीप्।",
    "ङीप्",
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.isIn("पति") && state.says(DerivationalEnvironment.YAJNA_SAMYOGA)

    override fun shape(state: DerivationState, stem: DerivationTerm) = state.finalBecomes(stem, Vyanjana.NA)
}
