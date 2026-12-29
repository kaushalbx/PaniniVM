package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.52 लवणाट्ठञ्: लावणिक. */
object LavanatthanSutra : TaddhitaAffixSutra(
    "4.4.52", "लवणाट्ठञ्",
    "लवण से प्रकृत अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.PANYA), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("लवण")
}
