package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.7 समि ख्यः: गोसंख्य. */
object SamiKhyahSutra : KrtAffixSutra(
    "3.2.7", "समि ख्यः",
    "सम्-पूर्वक ख्या से कर्म उपपद रहते क होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("क"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.pre == "सम्" && it.root("ख्या")
}
