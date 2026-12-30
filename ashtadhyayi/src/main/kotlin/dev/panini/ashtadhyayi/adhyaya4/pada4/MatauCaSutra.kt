package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.136 मतौ च: सहस्रिय. */
object MatauCaSutra : TaddhitaAffixSutra(
    "4.4.136", "मतौ च",
    "सहस्र से सूत्र के अर्थ में घ होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("घ"), blocks = setOf("5.2.94", "5.2.107", "5.2.115", "5.2.121", "5.2.122", "5.2.102", "5.2.103"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सहस्र") && state.says(DerivationalEnvironment.CHANDAS)
}
