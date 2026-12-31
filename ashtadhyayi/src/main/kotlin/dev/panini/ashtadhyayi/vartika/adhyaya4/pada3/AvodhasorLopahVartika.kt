package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.8: अवम, अधम. */
object AvodhasorLopahVartika : TaddhitaAffixSutra(
    "vartika:4.3.8:avodhasor-lopah", "अवोऽधसोर्लोपश्च",
    "अवस् और अधस् से शैषिक अर्थ में म होता है और अन्त्य का लोप होता है।",
    TaddhitaArtha.shaishika, listOf("म"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अवस्", "अधस्")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when {
        stem.isIn("अवस्") -> state.stemBecomes(stem, "अव")
        stem.isIn("अधस्") -> state.stemBecomes(stem, "अध")
        else -> state
    }
}
