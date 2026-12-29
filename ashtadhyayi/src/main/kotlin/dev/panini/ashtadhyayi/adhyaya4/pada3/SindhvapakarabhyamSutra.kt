package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.32 सिन्ध्वपकराभ्यां कन्: सिन्धुक, सैन्धव, अपकरक, आपकर. */
object SindhvapakarabhyamSutra : TaddhitaAffixSutra(
    "4.3.32", "सिन्ध्वपकराभ्यां कन्",
    "सिन्धु, अपकर से प्रकृत अर्थ में कन् विकल्प से होता है।",
    setOf(DerivationalMeaning.JATA), listOf("कन्"), vibhasha = true, blocks = setOf("4.2.114", "4.3.11", "4.3.16", "4.3.25"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सिन्धु", "अपकर")
}
