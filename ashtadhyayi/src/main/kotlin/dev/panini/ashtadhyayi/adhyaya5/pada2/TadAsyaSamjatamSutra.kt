package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.36 तदस्य संजातं तारकादिभ्य इतच्: तारकित, पुष्पित. */
object TadAsyaSamjatamSutra : TaddhitaAffixSutra(
    "5.2.36", "तदस्य संजातं तारकादिभ्य इतच्",
    "तारकादि से वह इसमें उत्पन्न हुआ अर्थ में इतच् होता है।",
    setOf(DerivationalMeaning.SAMJATA), listOf("इतच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(172) || stem.isIn("तारका", "पुष्प")
}
