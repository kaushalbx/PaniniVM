package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.135 सहस्रेण संमितौ घः: सहस्रिय. */
object SahasrenaSammitauSutra : TaddhitaAffixSutra(
    "4.4.135", "सहस्रेण संमितौ घः",
    "सहस्र से सूत्र के अर्थ में घ होता है।",
    setOf(DerivationalMeaning.SAMMITA), listOf("घ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सहस्र") && state.says(DerivationalEnvironment.CHANDAS)
}
