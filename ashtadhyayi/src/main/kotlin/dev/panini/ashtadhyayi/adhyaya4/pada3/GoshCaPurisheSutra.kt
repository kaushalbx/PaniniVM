package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.145 गोश्च पुरीषे: गोमय. */
object GoshCaPurisheSutra : TaddhitaAffixSutra(
    "4.3.145", "गोश्च पुरीषे",
    "गो से पुरीष अर्थ में मयट् होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("मयट्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("गो") && state.says(DerivationalEnvironment.PURISHA)
}
