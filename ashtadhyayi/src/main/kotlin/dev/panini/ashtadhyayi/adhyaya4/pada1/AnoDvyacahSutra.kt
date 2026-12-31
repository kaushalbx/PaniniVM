package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 4.1.156 अणो द्व्यचः: कार्त्रायणि, हार्त्रायणि.
 *
 * Vārttika: `TyadadinamVaPhinVartika`.
 */
object AnoDvyacahSutra : TaddhitaAffixSutra(
    "4.1.156", "अणो द्व्यचः",
    "कार्त्र, हार्त्र से प्रकृत अर्थ में फिञ् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("फिञ्"), blocks = setOf("4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कार्त्र", "हार्त्र")
}
