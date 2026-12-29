package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.23 चूर्णादिनिः: चूर्णिन्. */
object CurnadInihSutra : TaddhitaAffixSutra(
    "4.4.23", "चूर्णादिनिः",
    "चूर्ण से संसृष्ट अर्थ में इनि होता है।",
    setOf(DerivationalMeaning.SAMSRSHTA), listOf("इनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("चूर्ण")
}
