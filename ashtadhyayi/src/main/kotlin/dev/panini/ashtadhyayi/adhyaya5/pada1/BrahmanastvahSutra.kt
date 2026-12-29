package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.136 ब्रह्मणस्त्वः: ब्रह्मत्व. */
object BrahmanastvahSutra : TaddhitaAffixSutra(
    "5.1.136", "ब्रह्मणस्त्वः",
    "ब्रह्मन् से प्रकृत अर्थ में त्व होता है।",
    setOf(DerivationalMeaning.TASYA_BHAVA), listOf("त्व"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ब्रह्मन्")
}
