package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.87 पदमस्मिन् दृश्यम्: पद्य. */
object PadamasminDrshyamSutra : TaddhitaAffixSutra(
    "4.4.87", "पदमस्मिन् दृश्यम्",
    "पद से वह इसमें दृश्य है के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.DRSHYA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पद")
}
