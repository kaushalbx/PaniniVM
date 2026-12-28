package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.81 बहुलमाभीक्ष्ण्ये: क्षीरपायिन्, कषायपायिन्. */
object BahulamAbhikshnyeSutra : KrtAffixSutra(
    "3.2.81", "बहुलमाभीक्ष्ण्ये",
    "बार-बार करने के अर्थ में णिनि होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("णिनिँ"), bars = setOf("3.2.3", "3.2.4", "3.2.8"),
) {
    override fun applies(it: KrtAsk) = it.upapada != null && it.says(ABHIKSHNYA)
}
