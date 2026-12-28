package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.80 उद्घनोऽत्याधानम्: उद्घन. */
object UdghanoAtyadhanamSutra : KrtAffixSutra(
    "3.3.80", "उद्घनोऽत्याधानम्",
    "लकड़ी रखने के आधार में उद्घन निपातन है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "उद्" && it.root("हन्") && it.says(ATYADHANA)

    override fun rootForm(ask: KrtAsk): String? = "घन्"
}
