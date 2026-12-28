package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.161 भञ्जभासमिदो घुरच्: भङ्गुर, भासुर, मेदुर. */
object BhanjabhasamidoGhuracSutra : KrtAffixSutra(
    "3.2.161", "भञ्जभासमिदो घुरच्",
    "भञ्ज्, भास्, मिद् से शील अर्थ में घुरच् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("घुरच्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("भञ्ज्", "भास्", "मिद्")
}
