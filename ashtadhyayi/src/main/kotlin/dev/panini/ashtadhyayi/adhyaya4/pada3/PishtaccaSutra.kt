package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.146 पिष्टाच्च: पिष्टमय. */
object PishtaccaSutra : TaddhitaAffixSutra(
    "4.3.146", "पिष्टाच्च",
    "पिष्ट से प्रकृत अर्थ में मयट् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("मयट्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पिष्ट")
}
