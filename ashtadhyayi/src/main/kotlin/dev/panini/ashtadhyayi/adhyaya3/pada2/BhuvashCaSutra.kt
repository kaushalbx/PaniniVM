package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.138 भुवश्च: भविष्णु. */
object BhuvashCaSutra : KrtAffixSutra(
    "3.2.138", "भुवश्च",
    "वेद में भू से शील अर्थ में इष्णुच् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("इष्णुच्"), bars = setOf("3.2.139"),
) {
    override fun applies(it: KrtAsk) = it.root("भू") && it.says(CHANDAS)
}
