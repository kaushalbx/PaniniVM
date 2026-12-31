package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 5.2.29 सम्प्रोदश्च कटच्: संकट/सङ्कट, प्रकट, उत्कट.
 *
 * Vārttikas: `AlabvadibhyoRajasiVartika`, `BhavaneKshetreShakataVartika`, `DvitveGoyugacVartika`, `GoshthadayahSthanadishuVartika`, `SanghateKatacVartika`, `ShattveShadgavacVartika`, `SneheTailacVartika`, `VistarePatacVartika`.
 */
object SamprodashcaKatacSutra : TaddhitaAffixSutra(
    "5.2.29", "सम्प्रोदश्च कटच्",
    "सम्, प्र, उद् से सूत्र के अर्थ में कटच् होता है।",
    setOf(DerivationalMeaning.UPASARGA_SVARTHA), listOf("कटच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सम्", "प्र", "उद्")
}
