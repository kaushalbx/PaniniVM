package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.87 निघो निमितम्: निघ. */
object NighoNimitamSutra : KrtAffixSutra(
    "3.3.87", "निघो निमितम्",
    "चारों ओर समान नाप में निघ होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "नि" && it.root("हन्") && it.says(NIMITA)

    override fun rootForm(ask: KrtAsk): String? = "घ्"
}
