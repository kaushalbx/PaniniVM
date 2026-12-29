package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.76 पन्थो ण नित्यम्: पान्थ. */
object PanthoNaNityamSutra : TaddhitaAffixSutra(
    "5.1.76", "पन्थो ण नित्यम्",
    "पथिन् से उस पर नित्य जाने वाले के अर्थ में ण होता है।",
    setOf(DerivationalMeaning.NITYAM_YATI), listOf("ण"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पथिन्")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "पथिन्" -> state.stemBecomes(stem, "पन्थ")
        else -> state
    }
}
