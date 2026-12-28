package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.31 यज्ञे समि स्तुवः: संस्ताव, संस्तव. */
object YajneSamiStuvahSutra : KrtAffixSutra(
    "3.3.31", "यज्ञे समि स्तुवः",
    "यज्ञ के विषय में सम्-स्तु से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "सम्" && it.root("स्तु") && it.says(YAJNAKARMA)
}
