package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.4 कुलत्थकोपधादण्: कौलत्थ, तैत्तिडीक, दार्दभक. */
object KulatthakopadhadanSutra : TaddhitaAffixSutra(
    "4.4.4", "कुलत्थकोपधादण्",
    "कुलत्थ, तित्तिडीक, दर्दभक से प्रकृत अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.SAMSKRTA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कुलत्थ", "तित्तिडीक", "दर्दभक")
}
