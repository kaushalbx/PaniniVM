package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.53 आढकाचितपात्रात् खोऽन्यतरस्याम्: आढकीन, आढकिक, आचितीन, आचितिक, पात्रीण, पात्रिक. */
object AdhakacitapatratSutra : TaddhitaAffixSutra(
    "5.1.53", "आढकाचितपात्रात् खोऽन्यतरस्याम्",
    "आढक, आचित, पात्र से उतना समाने या पकाने वाले के अर्थ में ख विकल्प से होता है।",
    setOf(DerivationalMeaning.SAMBHAVATI_PACATI), listOf("ख"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("आढक", "आचित", "पात्र")
}
