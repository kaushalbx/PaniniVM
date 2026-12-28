package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.130 इङ्धार्योः शत्रकृच्छ्रिणि: अधीयत्, धारयत्. */
object IngdharyohShatrSutra : KrtAffixSutra(
    "3.2.130", "इङ्धार्योः शत्रकृच्छ्रिणि",
    "बिना कष्ट के करने में इङ् और धारि से शतृ होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("शतृँ"),
) {
    override fun applies(it: KrtAsk) = it.says(AKRCCHRIN) && (it.id == "02.0041" && it.pre == "अधि" || it.nic && it.root("धृ"))
}
