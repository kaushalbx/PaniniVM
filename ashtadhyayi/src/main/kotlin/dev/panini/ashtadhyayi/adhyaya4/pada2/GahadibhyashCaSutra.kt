package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.toVarnas

/**
 * 4.2.138 गहादिभ्यश्च: गहीय.
 *
 * Vārttikas: `DevasyaCaVartika`, `VenukadibhyashChanVartika`.
 */
object GahadibhyashCaSutra : TaddhitaAffixSutra(
    "4.2.138", "गहादिभ्यश्च",
    "गहादि से शैषिक अर्थों में छ होता है।",
    TaddhitaArtha.shaishika, listOf("छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(111) || stem.isIn("जन", "पर", "स्व")
    /** कुग्जनस्य परस्य च, स्वस्य च (gaṇasūtras): जनकीय, परकीय, स्वकीय. */
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = if (stem.isIn("जन", "पर", "स्व"))
        state.replaceTermVarnaRange(stem.id, stem.varnas.lastIndex, 1, "अक्".toVarnas(), mapOf(0 to 0), sutra) else state
}
