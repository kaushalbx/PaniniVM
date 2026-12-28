package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.76 हनश्च वधः: वध, प्रघात. */
object HanashCaVadhahSutra : KrtAffixSutra(
    "3.3.76", "हनश्च वधः",
    "भाव में उपसर्ग-रहित हन् से अप् और वध आदेश होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.meaning == DerivationalMeaning.BHAVA && it.pres.isEmpty() && it.root("हन्") && !it.says(MURTI)

    override fun rootForm(ask: KrtAsk): String? = "वध्"
}
