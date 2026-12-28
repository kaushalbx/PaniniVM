package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.28 निरभ्योः पूल्वोः: निष्पाव, अभिलाव. */
object NirabhyohPulvohSutra : KrtAffixSutra(
    "3.3.28", "निरभ्योः पूल्वोः",
    "निर्-पू और अभि-लू से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.pre in setOf("निर्", "निस्") && it.root("पू") || it.pre == "अभि" && it.root("लू")
}
