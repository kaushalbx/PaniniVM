package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.86 पूर्वादिनिः: पूर्विन्. */
object PurvadInihSutra : TaddhitaAffixSutra(
    "5.2.86", "पूर्वादिनिः",
    "पूर्व से, इसने किया इस अर्थ में, इनि होता है।",
    setOf(DerivationalMeaning.ANENA), listOf("इनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पूर्व")
}
