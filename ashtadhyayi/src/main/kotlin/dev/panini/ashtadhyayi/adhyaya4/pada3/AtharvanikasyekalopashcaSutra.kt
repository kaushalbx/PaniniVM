package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.133 आथर्वणिकस्येकलोपश्च: आथर्वण. */
object AtharvanikasyekalopashcaSutra : TaddhitaAffixSutra(
    "4.3.133", "आथर्वणिकस्येकलोपश्च",
    "आथर्वणिक से प्रकृत अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("आथर्वणिक")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "आथर्वणिक" -> state.stemBecomes(stem, "आथर्वण")
        else -> state
    }
}
