package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.128 आतो युच्: ईषत्पान, दुष्पान, सुपान. */
object AtoYucSutra : KrtAffixSutra(
    "3.3.128", "आतो युच्",
    "ईषत्, दुस्, सु उपपद रहते आकारान्त से कठिन-सरल अर्थ में युच् होता है।",
    senses = setOf(DerivationalMeaning.KRCCHRAKRCCHRA),
    affixes = listOf("युच्"),
) {
    override fun applies(it: KrtAsk) = (it.up("ईषत्") || it.pre in setOf("दुस्", "दुर्", "सु")) && it.endsInA
}
