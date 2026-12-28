package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.3.83 स्तम्बे क च: स्तम्बघ्न, स्तम्बघन. */
object StambeKaCaSutra : KrtAffixSutra(
    "3.3.83", "स्तम्बे क च",
    "स्तम्ब उपपद रहते करण में हन् से क और अप् होते हैं।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA),
    affixes = listOf("क", "अप्"),
) {
    override fun applies(it: KrtAsk) = it.up("स्तम्ब") && it.root("हन्")

    override fun rootForm(ask: KrtAsk, affix: String): String? = if (affix == "अप्") "घन्" else null
}
