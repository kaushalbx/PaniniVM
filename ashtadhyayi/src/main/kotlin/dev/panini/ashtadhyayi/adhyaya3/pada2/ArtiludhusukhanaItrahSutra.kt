package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.184 अर्तिलूधूसूखनसहचर इत्रः: अरित्र, लवित्र, धवित्र. */
object ArtiludhusukhanaItrahSutra : KrtAffixSutra(
    "3.2.184", "अर्तिलूधूसूखनसहचर इत्रः",
    "ऋ, लू, धू, सू, खन्, सह्, चर् से करण में इत्र होता है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA),
    affixes = listOf("इत्र"),
) {
    override fun applies(it: KrtAsk) = it.root("ऋ", "लू", "धू", "सू", "खन्", "सह्", "चर्") && it.pres.isEmpty() && !it.says(SAMJNA)
}
