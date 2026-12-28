package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.160 सृघस्यदः क्मरच्: सृमर, घस्मर, अद्मर. */
object SrghasyadahKmaracSutra : KrtAffixSutra(
    "3.2.160", "सृघस्यदः क्मरच्",
    "सृ, घस्, अद् से शील अर्थ में क्मरच् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("क्मरच्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("सृ", "घस्", "अद्")
}
