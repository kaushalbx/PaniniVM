package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.47 परौ यज्ञे: उत्तरपरिग्राह; otherwise परिग्रह. */
object ParauYajneSutra : KrtAffixSutra(
    "3.3.47", "परौ यज्ञे",
    "यज्ञ-विषय में परि-पूर्वक ग्रह् से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "परि" && it.root("ग्रह्") && it.says(YAJNA_VISHAYA)
}
