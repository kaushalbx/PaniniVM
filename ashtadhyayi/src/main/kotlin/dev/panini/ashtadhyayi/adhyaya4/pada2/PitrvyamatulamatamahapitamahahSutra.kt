package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 4.2.36 पितृव्यमातुलमातामहपितामहाः: पितृव्य, मातुल, पितामह, मातामह.
 *
 * Vārttikas: `AverDugdheVartika`, `TilanNishphalatVartika`.
 */
object PitrvyamatulamatamahapitamahahSutra : TaddhitaAffixSutra(
    "4.2.36", "पितृव्यमातुलमातामहपितामहाः",
    "पितृ, मातृ से सूत्र के अर्थ में व्यत् होता है।",
    setOf(DerivationalMeaning.BHRATR_ARTHA, DerivationalMeaning.PITR_ARTHA), listOf("व्यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पितृ", "मातृ")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(when {
        state.context.requestedMeaning == DerivationalMeaning.PITR_ARTHA -> "डामहच्"
        stem.isIn("पितृ") -> "व्यत्"
        else -> "डुलच्"
    })
}
