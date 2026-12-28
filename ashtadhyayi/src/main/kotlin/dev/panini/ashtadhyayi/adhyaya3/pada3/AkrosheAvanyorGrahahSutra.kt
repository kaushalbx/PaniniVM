package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.45 आक्रोशेऽवन्योर्ग्रहः: अवग्राह, निग्राह, अवग्रह. */
object AkrosheAvanyorGrahahSutra : KrtAffixSutra(
    "3.3.45", "आक्रोशेऽवन्योर्ग्रहः",
    "शाप में अव, नि-पूर्वक ग्रह् से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.pre in setOf("अव", "नि") && it.root("ग्रह्") && it.says(AKROSHA)
}
