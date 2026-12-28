package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.16 पदरुजविशस्पृशो घञ्: पाद, रोग, वेश. */
object PadarujavishasprshoGhanSutra : KrtAffixSutra(
    "3.3.16", "पदरुजविशस्पृशो घञ्",
    "पद्, रुज्, विश्, स्पृश् से कर्ता में घञ् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.upapada == null && it.pres.isEmpty() && it.root("पद्", "रुज्", "विश्", "स्पृश्")
}
