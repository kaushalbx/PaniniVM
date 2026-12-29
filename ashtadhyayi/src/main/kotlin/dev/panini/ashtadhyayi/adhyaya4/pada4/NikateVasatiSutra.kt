package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.73 निकटे वसति: नैकटिक. */
object NikateVasatiSutra : TaddhitaAffixSutra(
    "4.4.73", "निकटे वसति",
    "निकट से वहाँ रहने वाले के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.VASATI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("निकट")
}
