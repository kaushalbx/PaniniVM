package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.86 सङ्घोद्घौ गणप्रशंसयोः: संघ, उद्घ. */
object SanghodghauGanaprashamsayohSutra : KrtAffixSutra(
    "3.3.86", "सङ्घोद्घौ गणप्रशंसयोः",
    "समूह में सङ्घ और प्रशंसा में उद्घ निपातन हैं।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.pre in setOf("सम्", "उद्") && it.root("हन्") && it.says(GANA_PRASHAMSA)

    override fun rootForm(ask: KrtAsk): String? = "घ्"
}
