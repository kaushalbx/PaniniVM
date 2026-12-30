package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.125 सम्बोधने च: हे पचन्, हे पचमान. */
object SambodhaneCaSutra : KrtAffixSutra(
    "3.2.125", "सम्बोधने च",
    "सम्बोधन में लट् के स्थान पर शतृ, शानच् होते हैं।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("शतृँ", "शानच्"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.SAMBODHANA)
}
