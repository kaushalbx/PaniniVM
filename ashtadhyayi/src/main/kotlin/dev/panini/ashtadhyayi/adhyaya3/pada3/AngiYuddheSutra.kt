package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.73 आङि युद्धे: आहव; otherwise आह्वाय. */
object AngiYuddheSutra : KrtAffixSutra(
    "3.3.73", "आङि युद्धे",
    "युद्ध अर्थ में आङ्-पूर्वक ह्वे से अप् और सम्प्रसारण होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "आङ्" && it.root("ह्वे") && it.says(YUDDHA)

    override fun rootForm(ask: KrtAsk): String? = "हु"
}
