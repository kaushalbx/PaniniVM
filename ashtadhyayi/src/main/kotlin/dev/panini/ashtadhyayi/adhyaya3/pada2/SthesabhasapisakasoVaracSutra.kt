package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.175 स्थेशभासपिसकसो वरच्: ईश्वर, पेस्वर, विकस्वर. */
object SthesabhasapisakasoVaracSutra : KrtAffixSutra(
    "3.2.175", "स्थेशभासपिसकसो वरच्",
    "स्था, ईश्, भास्, पिस्, वि-कस् से शील अर्थ में वरच् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("वरच्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("स्था", "ईश्", "भास्", "पेस्") || it.pre == "वि" && it.root("कस्")
}
