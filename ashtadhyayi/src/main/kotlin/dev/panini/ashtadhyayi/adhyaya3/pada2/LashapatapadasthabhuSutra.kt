package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.154 लषपतपदस्थाभूवृषहनकमगमशॄभ्य उकञ्: अपलाषुक, प्रपातुक, उपपादुक. */
object LashapatapadasthabhuSutra : KrtAffixSutra(
    "3.2.154", "लषपतपदस्थाभूवृषहनकमगमशॄभ्य उकञ्",
    "लष्, पत्, पद्, स्था, भू, वृष्, हन्, कम्, गम्, शॄ से शील अर्थ में उकञ् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("उकञ्"),
) {
    override fun applies(it: KrtAsk) = it.pres.size == 1 && it.pre != "उद्" && it.root("लष्", "पत्", "पद्", "स्था", "भू", "वृष्", "हन्", "गम्") && !(it.pre == "वि" && it.root("लष्")) || it.root("कम्", "शॄ")
}
