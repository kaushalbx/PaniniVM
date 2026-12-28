package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.85 उपघ्न आश्रये: उपघ्न. */
object UpaghnaAshrayeSutra : KrtAffixSutra(
    "3.3.85", "उपघ्न आश्रये",
    "निकटता में उपघ्न होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "उप" && it.root("हन्") && it.says(ASHRAYA)

    override fun rootForm(ask: KrtAsk): String? = "घ्न्"
}
