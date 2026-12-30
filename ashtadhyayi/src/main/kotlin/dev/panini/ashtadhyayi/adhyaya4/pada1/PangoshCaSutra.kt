package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.68 पङ्गोश्च: पङ्गू; and श्वश्रू, where श्वशुर loses its उ and अ. */
object PangoshCaSutra : StriAffixSutra(
    "4.1.68", "पङ्गोश्च",
    "पङ्गु से ऊङ् होता है।",
    "ऊङ्", blocks = setOf("4.1.4", "4.1.44", "4.1.48"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.isIn("पङ्गु", "श्वशुर")

    override fun shape(state: DerivationState, stem: DerivationTerm) = if (stem.isIn("श्वशुर")) state.stemBecomes(stem, "श्वश्र्".toVarnas()) else state
}
