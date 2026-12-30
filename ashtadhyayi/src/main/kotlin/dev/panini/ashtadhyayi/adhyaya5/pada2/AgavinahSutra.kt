package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.14 आगवीनः: आगवीन. */
object AgavinahSutra : TaddhitaAffixSutra(
    "5.2.14", "आगवीनः",
    "आगु से सूत्र के अर्थ में ख होता है।",
    setOf(DerivationalMeaning.KARMAKARIN), listOf("ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("आगु")
}
