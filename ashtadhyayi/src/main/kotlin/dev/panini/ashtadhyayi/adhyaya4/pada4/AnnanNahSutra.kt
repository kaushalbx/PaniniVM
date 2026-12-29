package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.85 अन्नाण्णः: आन्न. */
object AnnanNahSutra : TaddhitaAffixSutra(
    "4.4.85", "अन्नाण्णः",
    "अन्न से लब्धा अर्थ में ण होता है।",
    setOf(DerivationalMeaning.LABDHA), listOf("ण"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अन्न")
}
