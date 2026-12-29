package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.90 गृहपतिना संयुक्ते ञ्यः: गार्हपत्य. */
object GrhapatinaSamyukteSutra : TaddhitaAffixSutra(
    "4.4.90", "गृहपतिना संयुक्ते ञ्यः",
    "गृहपति से उससे संयुक्त के अर्थ में ञ्य होता है।",
    setOf(DerivationalMeaning.SAMYUKTA), listOf("ञ्य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("गृहपति")
}
