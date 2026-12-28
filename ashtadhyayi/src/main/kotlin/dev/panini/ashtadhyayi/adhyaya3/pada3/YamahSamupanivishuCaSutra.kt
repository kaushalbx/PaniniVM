package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.63 यमः समुपनिविषु च: संयाम, नियाम, याम. */
object YamahSamupanivishuCaSutra : KrtAffixSutra(
    "3.3.63", "यमः समुपनिविषु च",
    "सम्, उप, नि, वि और उपसर्ग-रहित यम् से विकल्प से अप् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = (it.pres.isEmpty() || it.pre in setOf("सम्", "उप", "नि", "वि")) && it.root("यम्")
}
