package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.32 अन्तर्वत्पतिवतोर्नुक्: अन्तर्वत्नी, a woman with child, and पतिवत्नी, one whose husband lives. The stems are irregular and have these senses alone. */
object AntarvatpativatorNukSutra : StriAffixSutra(
    "4.1.32", "अन्तर्वत्पतिवतोर्नुक्",
    "अन्तर्वत् और पतिवत् को नुक् और ङीप् होता है (गर्भिणी, जीवपति)।",
    "ङीप्", blocks = setOf("4.1.6"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.isIn("अन्तर्वत्", "पतिवत्")

    override fun shape(state: DerivationState, stem: DerivationTerm) = state.stemBecomes(stem, stem.varnas + Vyanjana.NA)
}
