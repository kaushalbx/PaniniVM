package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.81 अपघनोऽङ्गम्: अपघन. */
object ApaghanoAngamSutra : KrtAffixSutra(
    "3.3.81", "अपघनोऽङ्गम्",
    "अङ्ग अर्थ में अपघन निपातन है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "अप" && it.root("हन्") && it.says(ANGA_VISHESHA)

    override fun rootForm(ask: KrtAsk): String? = "घन्"
}
