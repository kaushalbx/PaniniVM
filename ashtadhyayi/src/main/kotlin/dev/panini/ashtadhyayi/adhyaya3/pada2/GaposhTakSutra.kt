package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.8 गापोष्टक्: सामग, शक्रग, सुराप. */
object GaposhTakSutra : KrtAffixSutra(
    "3.2.8", "गापोष्टक्",
    "उपसर्ग-रहित गै और पा से कर्म उपपद रहते टक् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("टक्"), bars = setOf("3.2.3"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.pres.isEmpty() && (it.root("गै") || it.root("पा") && it.up("सुरा", "शीधु"))
}
