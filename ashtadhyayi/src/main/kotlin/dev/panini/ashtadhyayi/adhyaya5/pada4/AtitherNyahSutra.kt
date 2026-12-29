package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.26 अतिथेर्ञ्यः: आतिथ्य. */
object AtitherNyahSutra : TaddhitaAffixSutra(
    "5.4.26", "अतिथेर्ञ्यः",
    "अतिथि से, उसके लिए इस अर्थ में, ञ्य होता है।",
    setOf(DerivationalMeaning.TADARTHYA), listOf("ञ्य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अतिथि")
}
