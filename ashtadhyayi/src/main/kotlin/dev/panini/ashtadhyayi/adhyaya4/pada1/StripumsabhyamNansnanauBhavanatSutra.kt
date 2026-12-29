package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.87 स्त्रीपुंसाभ्यां नञ्स्नञौ भवनात्: स्त्रैण, पौंस्न, in every sense before 5.2.1 but not that of वति. */
object StripumsabhyamNansnanauBhavanatSutra : TaddhitaAffixSutra(
    "4.1.87", "स्त्रीपुंसाभ्यां नञ्स्नञौ भवनात्",
    "स्त्री से नञ् और पुंस् से स्नञ् 5.2.1 से पहले के अर्थों में होते हैं।",
    DerivationalMeaning.entries.toSet() - TaddhitaArtha.notBeforeBhavana, listOf("नञ्"), blocks = setOf("4.1.95", "4.1.112", "4.1.120", "4.1.92"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("स्त्री", "पुंस्")
    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.isIn("स्त्री")) "नञ्" else "स्नञ्")
    /** पुंस् is a pada before स्नञ् (1.4.17), so its स् drops by 8.2.23: पौंस्न. */
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) =
        if (stem.isIn("पुंस्")) state.deleteTermVarnas(stem.id, stem.varnas.lastIndex, 1, "8.2.23") else state
}
