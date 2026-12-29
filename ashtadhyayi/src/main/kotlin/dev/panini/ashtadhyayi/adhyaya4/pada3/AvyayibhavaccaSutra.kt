package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.59 अव्ययीभावाच्च: पारिमुख्य, पारिहनव्य. */
object AvyayibhavaccaSutra : TaddhitaAffixSutra(
    "4.3.59", "अव्ययीभावाच्च",
    "परिमुख, परिहनु से प्रकृत अर्थ में ञ्य होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("ञ्य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("परिमुख", "परिहनु")
}
