package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 4.3.58 गम्भीराञ्ञ्यः: गाम्भीर्य.
 *
 * Vārttika: `BahirDevaPancajanebhyahVartika`.
 */
object GambhirannyahSutra : TaddhitaAffixSutra(
    "4.3.58", "गम्भीराञ्ञ्यः",
    "गम्भीर से प्रकृत अर्थ में ञ्य होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("ञ्य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("गम्भीर")
}
