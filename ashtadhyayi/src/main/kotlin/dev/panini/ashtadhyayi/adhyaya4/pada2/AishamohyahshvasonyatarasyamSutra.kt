package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.105 ऐषमोह्यःश्वसोऽन्यतरस्याम्: ह्यस्त्य, ह्यस्तन, श्वस्त्य, श्वस्तन. */
object AishamohyahshvasonyatarasyamSutra : TaddhitaAffixSutra(
    "4.2.105", "ऐषमोह्यःश्वसोऽन्यतरस्याम्",
    "ऐषमस्, ह्यस्, श्वस् से शैषिक अर्थ में त्यप् विकल्प से होता है।",
    TaddhitaArtha.shaishika, listOf("त्यप्"), vibhasha = true, blocks = setOf("4.3.23", "4.3.15", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ऐषमस्", "ह्यस्", "श्वस्")
}
