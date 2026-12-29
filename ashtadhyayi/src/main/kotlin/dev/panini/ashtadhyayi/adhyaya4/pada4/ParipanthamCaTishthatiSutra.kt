package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.36 परिपन्थं च तिष्ठति: पारिपन्थिक. */
object ParipanthamCaTishthatiSutra : TaddhitaAffixSutra(
    "4.4.36", "परिपन्थं च तिष्ठति",
    "परिपन्थ से प्रकृत अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.HANTI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("परिपन्थ")
}
