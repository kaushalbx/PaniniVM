package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 5.1.9 आत्मन्विश्वजनभोगोत्तरपदात्खः: आत्मनीन, विश्वजनीन, मातृभोगीण.
 *
 * Vārttikas: `AcaryadAnatvamCaVartika`, `MahajananNityamThanVartika`, `PancajanadUpasankhyanamVartika`, `SarvajanatThanKhashCaVartika`.
 */
object AtmanvishvajanabhogaKhahSutra : TaddhitaAffixSutra(
    "5.1.9", "आत्मन्विश्वजनभोगोत्तरपदात्खः",
    "आत्मन्, विश्वजन और भोग-अन्त से हित अर्थ में ख होता है।",
    setOf(DerivationalMeaning.HITA), listOf("ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("आत्मन्", "विश्वजन") || stem.endsWith("भोग")
}
