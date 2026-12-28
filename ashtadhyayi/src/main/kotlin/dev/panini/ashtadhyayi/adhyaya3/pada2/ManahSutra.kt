package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.82 मनः: दर्शनीयमानिन्, शोभनमानिन्. */
object ManahSutra : KrtAffixSutra(
    "3.2.82", "मनः",
    "सुबन्त उपपद रहते मन् से णिनि होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("णिनिँ"),
) {
    override fun applies(it: KrtAsk) = it.upapada != null && it.root("मन्")
}
