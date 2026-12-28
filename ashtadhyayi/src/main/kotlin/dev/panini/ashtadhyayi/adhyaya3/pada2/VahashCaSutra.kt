package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.64 वहश्च: प्रष्ठवाह्, दित्यवाह्. */
object VahashCaSutra : KrtAffixSutra(
    "3.2.64", "वहश्च",
    "छन्द में सुबन्त उपपद रहते वह् से ण्वि होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ण्वि"),
) {
    override fun applies(it: KrtAsk) = it.upapada != null && it.says(CHANDAS) && it.root("वह्")
}
