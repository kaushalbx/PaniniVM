package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.34 विभाषा सपूर्वस्य: वृद्धपत्नी or वृद्धपति. */
object VibhashaSapurvasyaSutra : StriAffixSutra(
    "4.1.34", "विभाषा सपूर्वस्य",
    "पूर्वपद सहित पति शब्द के अन्त्य को विकल्प से न् होता है।",
    "ङीप्", vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.headIs("पति") && stem.varnas.lastOrNull() == Svara.I

    override fun shape(state: DerivationState, stem: DerivationTerm) = state.finalBecomes(stem, Vyanjana.NA)
}
