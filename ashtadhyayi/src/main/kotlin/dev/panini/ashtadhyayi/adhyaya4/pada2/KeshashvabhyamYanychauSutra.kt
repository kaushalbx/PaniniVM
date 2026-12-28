package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.48 केशाश्वाभ्यां यञ्छावन्यतरस्याम्: कैश्य / कैशिक, अश्वीय / आश्व. */
object KeshashvabhyamYanychauSutra : TaddhitaAffixSutra(
    "4.2.48", "केशाश्वाभ्यां यञ्छावन्यतरस्याम्",
    "केश से यञ् और अश्व से छ समूह अर्थ में विकल्प से होते हैं।",
    setOf(DerivationalMeaning.SAMUHA), listOf("यञ्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("केश", "अश्व")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.isIn("केश")) "यञ्" else "छ")
}
