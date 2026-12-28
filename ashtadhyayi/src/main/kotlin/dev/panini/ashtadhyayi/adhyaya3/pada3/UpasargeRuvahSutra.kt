package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.22 उपसर्गे रुवः: संराव, उपराव. */
object UpasargeRuvahSutra : KrtAffixSutra(
    "3.3.22", "उपसर्गे रुवः",
    "उपसर्ग-पूर्वक रु से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isNotEmpty() && it.pre != "आङ्" && it.root("रु")
}
