package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.168 कंसीयपरशव्ययोर्यञञौ लुक् च: कांस्य, पारशव. */
object KamsiyaparashavyayoryananauSutra : TaddhitaAffixSutra(
    "4.3.168", "कंसीयपरशव्ययोर्यञञौ लुक् च",
    "कंसीय, परशव्य से प्रकृत अर्थ में यञ् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("यञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कंसीय", "परशव्य")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(when (stem.surface) {
        "परशव्य" -> "अञ्"
        else -> "यञ्"
    })

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "कंसीय" -> state.stemBecomes(stem, "कंस")
        "परशव्य" -> state.stemBecomes(stem, "परशु")
        else -> state
    }
}
