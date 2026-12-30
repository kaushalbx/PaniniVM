package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.17 सृपितृदोः कसुन्: पुरा क्रूरस्य विसृपः, पुरा जत्रुभ्य आतृदः. */
object SrpitrdohKasunSutra : KrtAffixSutra(
    "3.4.17", "सृपितृदोः कसुन्",
    "वेद में दूसरी क्रिया को लक्षित करने पर सृप् और तृद् से कसुन् होता है।",
    senses = setOf(DerivationalMeaning.TUMARTHA),
    affixes = listOf("कसुन्"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.CHANDAS) && it.says(DerivationalEnvironment.BHAVA_LAKSHANA) && it.root("सृप्", "तृद्")
}
