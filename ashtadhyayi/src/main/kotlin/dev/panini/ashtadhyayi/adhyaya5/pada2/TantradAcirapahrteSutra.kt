package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.70 तन्त्रादचिरापहृते: तन्त्रक, a cloth fresh from the loom. */
object TantradAcirapahrteSutra : TaddhitaAffixSutra(
    "5.2.70", "तन्त्रादचिरापहृते",
    "तन्त्र से अभी उतारे गये के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.ACIRAPAHRTA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("तन्त्र")
}
