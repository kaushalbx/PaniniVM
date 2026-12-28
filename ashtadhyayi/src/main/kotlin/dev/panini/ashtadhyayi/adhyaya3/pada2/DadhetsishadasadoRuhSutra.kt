package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.159 दाधेट्सिशदसदो रुः: दारु, धारु, सेरु. */
object DadhetsishadasadoRuhSutra : KrtAffixSutra(
    "3.2.159", "दाधेट्सिशदसदो रुः",
    "दा, धे, सि, शद्, सद् से शील अर्थ में रु होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("रु"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("दा", "धे", "सि", "शद्", "सद्")
}
