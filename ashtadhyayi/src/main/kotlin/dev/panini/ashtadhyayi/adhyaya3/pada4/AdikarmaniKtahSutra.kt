package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.71 आदिकर्मणि क्तः कर्तरि च: प्रकृतः कटं देवदत्तः, प्रभुक्त ओदनं देवदत्तः. */
object AdikarmaniKtahSutra : KrtAffixSutra(
    "3.4.71", "आदिकर्मणि क्तः कर्तरि च",
    "क्रिया के आरम्भ में क्त कर्ता में भी होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("क्त"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.ADIKARMAN)
}
