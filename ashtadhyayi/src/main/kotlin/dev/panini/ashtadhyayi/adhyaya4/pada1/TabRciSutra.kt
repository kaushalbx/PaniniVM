package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.9 टाबृचि: a verse of the Veda with two quarters is द्विपदा. */
object TabRciSutra : StriAffixSutra(
    "4.1.9", "टाबृचि",
    "ऋचा वाच्य हो तो पाद् अन्त वाले प्रातिपदिक से टाप् होता है।",
    "टाप्", blocks = setOf("4.1.8"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.headIs("पाद") && stem.varnas.lastOrNull() == Vyanjana.DA && state.says(DerivationalEnvironment.RK)
}
