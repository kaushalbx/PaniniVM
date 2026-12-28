package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.156 प्रजोरिनिः: प्रजविन्. */
object PrajorInihSutra : KrtAffixSutra(
    "3.2.156", "प्रजोरिनिः",
    "प्र-पूर्वक जु से शील अर्थ में इनि होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("इनिँ"),
) {
    override fun applies(it: KrtAsk) = it.pre == "प्र" && it.root("जु")
}
