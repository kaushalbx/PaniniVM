package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.63 सुखप्रियादानुलोम्ये: सुखा, प्रिया. */
object SukhapriyadanulomyeSutra : TaddhitaAffixSutra(
    "5.4.63", "सुखप्रियादानुलोम्ये",
    "सुख, प्रिय से सूत्र के अर्थ में डाच् होता है।",
    setOf(DerivationalMeaning.KRNO_YOGA), listOf("डाच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सुख", "प्रिय")
}
