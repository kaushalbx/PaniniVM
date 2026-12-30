package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.28 वेः शालच्छङ्कटचौ: विशाल, विशङ्कट, विकट. */
object VehShalacchankatacauSutra : TaddhitaAffixSutra(
    "5.2.28", "वेः शालच्छङ्कटचौ",
    "वि से सूत्र के अर्थ में शालच् और शङ्कटच् और कटच् होता है।",
    setOf(DerivationalMeaning.UPASARGA_SVARTHA), listOf("शालच्", "शङ्कटच्", "कटच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वि")
}
