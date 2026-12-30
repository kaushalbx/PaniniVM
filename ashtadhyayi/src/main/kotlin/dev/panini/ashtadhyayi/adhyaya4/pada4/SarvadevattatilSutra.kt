package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.142 सर्वदेवात्तातिल्: सर्वताति, देवताति. */
object SarvadevattatilSutra : TaddhitaAffixSutra(
    "4.4.142", "सर्वदेवात्तातिल्",
    "सर्व, देव से सूत्र के अर्थ में तातिल् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("तातिल्"), blocks = setOf("5.4.27"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सर्व", "देव") && state.says(DerivationalEnvironment.CHANDAS)
}
