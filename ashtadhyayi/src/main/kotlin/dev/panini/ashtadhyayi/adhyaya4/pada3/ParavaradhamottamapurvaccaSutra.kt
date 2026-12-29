package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.5 परावराधमोत्तमपूर्वाच्च: परार्ध्य, अवरार्ध्य, उत्तमार्ध्य. */
object ParavaradhamottamapurvaccaSutra : TaddhitaAffixSutra(
    "4.3.5", "परावराधमोत्तमपूर्वाच्च",
    "परार्ध, अवरार्ध, अधमार्ध, उत्तमार्ध से शैषिक अर्थ में यत् होता है।",
    TaddhitaArtha.shaishika, listOf("यत्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("परार्ध", "अवरार्ध", "अधमार्ध", "उत्तमार्ध")
}
