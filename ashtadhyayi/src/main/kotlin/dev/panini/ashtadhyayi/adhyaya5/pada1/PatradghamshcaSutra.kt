package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.68 पात्राद्घंश्च: पात्रिय, पात्र्य. */
object PatradghamshcaSutra : TaddhitaAffixSutra(
    "5.1.68", "पात्राद्घंश्च",
    "पात्र से प्रकृत अर्थ में घन् और यत् होता है।",
    setOf(DerivationalMeaning.ARHATI), listOf("घन्", "यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पात्र")
}
