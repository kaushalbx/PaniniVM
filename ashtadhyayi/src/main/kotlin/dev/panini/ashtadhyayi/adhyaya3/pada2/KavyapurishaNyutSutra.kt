package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.65 कव्यपुरीषपुरीष्येषु ञ्युट्: कव्यवाहन, पुरीषवाहण, पुरीष्यवाहन. */
object KavyapurishaNyutSutra : KrtAffixSutra(
    "3.2.65", "कव्यपुरीषपुरीष्येषु ञ्युट्",
    "छन्द में कव्य, पुरीष, पुरीष्य उपपद रहते वह् से ञ्युट् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ञ्युट्"), bars = setOf("3.2.64"),
) {
    override fun applies(it: KrtAsk) = it.up("कव्य", "पुरीष", "पुरीष्य") && it.says(CHANDAS) && it.root("वह्")
}
