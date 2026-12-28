package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.79 अगारैकदेशे प्रघणः प्रघाणश्च: प्रघण, प्रघाण. */
object AgaraikadesePraghanahSutra : KrtAffixSutra(
    "3.3.79", "अगारैकदेशे प्रघणः प्रघाणश्च",
    "घर के एक भाग में प्रघण और प्रघाण निपातन हैं।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्", "घञ्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "प्र" && it.root("हन्") && it.says(AGARA_EKADESHA)

    override fun rootForm(ask: KrtAsk): String? = "घण्"
}
