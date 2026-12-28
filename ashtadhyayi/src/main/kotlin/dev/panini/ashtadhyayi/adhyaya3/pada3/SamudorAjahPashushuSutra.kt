package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.69 समुदोरजः पशुषु: समज, उदज. */
object SamudorAjahPashushuSutra : KrtAffixSutra(
    "3.3.69", "समुदोरजः पशुषु",
    "पशुओं के विषय में सम्, उद्-पूर्वक अज् से अप् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.pre in setOf("सम्", "उद्") && it.root("अज्") && it.says(PASHU)
}
