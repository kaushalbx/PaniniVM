package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.50 विभाषाऽऽङि रुप्लुवोः: आरव, आप्लव. */
object VibhashangiRupluvohSutra : KrtAffixSutra(
    "3.3.50", "विभाषाऽऽङि रुप्लुवोः",
    "आङ्-पूर्वक रु, प्लु से विकल्प से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.pre == "आङ्" && it.root("रु", "प्लु")
}
