package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.63 छन्दसि सहः: तुरासाह्, long by 6.3.137. */
object ChandasiSahahSutra : KrtAffixSutra(
    "3.2.63", "छन्दसि सहः",
    "छन्द में सुबन्त उपपद रहते सह् से ण्वि होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ण्वि"),
) {
    override fun applies(it: KrtAsk) = it.upapada != null && it.says(CHANDAS) && it.root("सह्")

    override fun upapadaForm(ask: KrtAsk): String? = if (ask.up("तुर")) "तुरा" else null
}
