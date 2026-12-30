package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.148 हश्च व्रीहिकालयोः: हायना व्रीहयः, हायनः संवत्सरः. */
object HashCaVrihikalayohSutra : KrtAffixSutra(
    "3.1.148", "हश्च व्रीहिकालयोः",
    "व्रीहि और काल अर्थ में हा से ण्युट् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ण्युट्"), bars = setOf("3.1.141"),
) {
    override fun applies(it: KrtAsk) = it.id in setOf("03.0008", "03.0009") && it.says(DerivationalEnvironment.VRIHI_KALA)
}
