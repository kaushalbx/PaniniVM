package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.27 छन्दसि वनसनरक्षिमथाम्: ब्रह्मवनि, गोसनि, पथिरक्षि, हविर्मथि. */
object ChandasiVanasanaSutra : KrtAffixSutra(
    "3.2.27", "छन्दसि वनसनरक्षिमथाम्",
    "छन्द में कर्म उपपद रहते वन्, सन्, रक्ष्, मथ् से इन् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("इन्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.says(CHANDAS) && it.root("वन्", "सन्", "रक्ष्", "मथ्")
}
