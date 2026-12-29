package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.87 कुमुदनडवेतसेभ्यो ड्मतुप्: कुमुद्वत्, नड्वत्, वेतस्वत्, महिष्मत्. */
object KumudanadavetasebhyoSutra : TaddhitaAffixSutra(
    "4.2.87", "कुमुदनडवेतसेभ्यो ड्मतुप्",
    "कुमुद, नड, वेतस, महिष से चातुरर्थिक अर्थ में ड्मतुँप् होता है।",
    TaddhitaArtha.caturartha, listOf("ड्मतुँप्"), vibhasha = true, blocks = setOf("4.2.88", "4.2.91", "4.2.80"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कुमुद", "नड", "वेतस", "महिष")
    override fun declinable(stem: DerivationTerm) = stem.isIn("नड", "वेतस")
}
