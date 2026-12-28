package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.52 लक्षणे जायापत्योष्टक्: जायाघ्न, पतिघ्न. */
object LakshaneJayapatyoshTakSutra : KrtAffixSutra(
    "3.2.52", "लक्षणे जायापत्योष्टक्",
    "लक्षण वाले कर्ता में जाया, पति उपपद रहते हन् से टक् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("टक्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("जाया", "पति") && it.root("हन्") && it.says(LAKSHANA)
}
