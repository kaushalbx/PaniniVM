package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.23 समि युद्रुदुवः: संयाव, सन्द्राव. */
object SamiYudruduvahSutra : KrtAffixSutra(
    "3.3.23", "समि युद्रुदुवः",
    "सम्-पूर्वक यु, द्रु, दु से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "सम्" && it.root("यु", "द्रु", "दु")
}
