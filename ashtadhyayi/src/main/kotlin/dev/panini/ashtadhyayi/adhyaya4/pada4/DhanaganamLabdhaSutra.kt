package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.84 धनगणं लब्धा: धन्य, गण्य. */
object DhanaganamLabdhaSutra : TaddhitaAffixSutra(
    "4.4.84", "धनगणं लब्धा",
    "धन और गण से उसे पाने वाला अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.LABDHA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("धन", "गण")
}
