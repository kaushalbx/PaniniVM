package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.88 नडशादाड्ड्वलच्: नड्वल, शाद्वल. */
object NadashadaddvalacSutra : TaddhitaAffixSutra(
    "4.2.88", "नडशादाड्ड्वलच्",
    "नड, शाद से चातुरर्थिक अर्थ में ड्वलच् होता है।",
    TaddhitaArtha.caturartha, listOf("ड्वलच्"), vibhasha = true, blocks = setOf("4.2.91", "4.2.80"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("नड", "शाद")
    override fun declinable(stem: DerivationTerm) = stem.isIn("नड")
}
