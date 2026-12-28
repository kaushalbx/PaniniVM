package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.187 ञीतः क्तः: मिन्न, धृष्ट. */
object NitahKtahSutra : KrtAffixSutra(
    "3.2.187", "ञीतः क्तः",
    "ञि इत् वाले धातु से वर्तमान में क्त होता है।",
    senses = setOf(DerivationalMeaning.VARTAMANA_KTA),
    affixes = listOf("क्त"),
) {
    override fun applies(it: KrtAsk) = it.upadesha.startsWith("ञि")
}
