package dev.panini.ashtadhyayi.vartika.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.3.71: तूष्णीक, one given to silence. */
object ShileKoMalopahVartika : TaddhitaAffixSutra(
    "vartika:5.3.71:shile-ko-malopah", "शीले को मलोपश्च वक्तव्यः",
    "तूष्णीम् से उसके शील वाले के अर्थ में क होता है और म् का लोप होता है।",
    setOf(DerivationalMeaning.SHILA), listOf("क"), ungoverned = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("तूष्णीम्")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "तूष्णी")
}
