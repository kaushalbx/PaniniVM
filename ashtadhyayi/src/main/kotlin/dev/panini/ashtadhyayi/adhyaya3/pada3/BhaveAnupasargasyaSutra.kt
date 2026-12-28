package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.75 भावेऽनुपसर्गस्य: हव. */
object BhaveAnupasargasyaSutra : KrtAffixSutra(
    "3.3.75", "भावेऽनुपसर्गस्य",
    "भाव में उपसर्ग-रहित ह्वे से संप्रसारण और अप् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.meaning == DerivationalMeaning.BHAVA && it.pres.isEmpty() && it.root("ह्वे")

    override fun rootForm(ask: KrtAsk): String? = "हु"
}
