package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.9 वामदेवाड्ड्यड्ड्यौ: वामदेव्य. */
object VamadevaddyaddyauSutra : TaddhitaAffixSutra(
    "4.2.9", "वामदेवाड्ड्यड्ड्यौ",
    "वामदेव से प्रकृत अर्थ में ड्य होता है।",
    setOf(DerivationalMeaning.DRSHTA_SAMA), listOf("ड्य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वामदेव")
}
