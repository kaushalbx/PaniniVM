package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.62 अनुब्राह्मणादिनिः: अनुब्राह्मणिन्. */
object AnubrahmanadinihSutra : TaddhitaAffixSutra(
    "4.2.62", "अनुब्राह्मणादिनिः",
    "अनुब्राह्मण से प्रकृत अर्थ में इनिँ होता है।",
    setOf(DerivationalMeaning.ADHYAYANA_VEDANA), listOf("इनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अनुब्राह्मण")
}
