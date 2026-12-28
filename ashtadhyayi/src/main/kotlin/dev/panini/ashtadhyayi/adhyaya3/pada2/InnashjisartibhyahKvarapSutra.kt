package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.163 इण्नश्जिसर्तिभ्यः क्वरप्: इत्वर, नश्वर. */
object InnashjisartibhyahKvarapSutra : KrtAffixSutra(
    "3.2.163", "इण्नश्जिसर्तिभ्यः क्वरप्",
    "इण्, नश्, जि, सृ से शील अर्थ में क्वरप् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("क्वरप्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("इ", "नश्", "जि", "सृ") && !it.nic
}
