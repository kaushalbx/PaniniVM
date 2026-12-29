package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.85 समायाः खः: समीन. */
object SamayahKhahSutra : TaddhitaAffixSutra(
    "5.1.85", "समायाः खः",
    "समा से प्रकृत अर्थ में ख होता है।",
    setOf(DerivationalMeaning.ADHISHTADI), listOf("ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("समा")
}
