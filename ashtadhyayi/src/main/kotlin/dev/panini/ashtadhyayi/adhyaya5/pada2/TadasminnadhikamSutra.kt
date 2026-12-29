package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.45 तदस्मिन्नधिकमिति दशान्ताड्डः: एकादशं शतम्, a hundred and eleven. */
object TadasminnadhikamSutra : TaddhitaAffixSutra(
    "5.2.45", "तदस्मिन्नधिकमिति दशान्ताड्डः",
    "इतना इसमें अधिक है इस अर्थ में दशन्-अन्त से ड होता है।",
    setOf(DerivationalMeaning.ADHIKA_ASMIN), listOf("ड"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("दशन्")
}
