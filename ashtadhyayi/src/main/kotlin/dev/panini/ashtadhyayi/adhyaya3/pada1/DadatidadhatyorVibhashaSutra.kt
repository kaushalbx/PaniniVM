package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.139 ददातिदधात्योर्विभाषा: ददः, दायः; दधः, धायः. */
object DadatidadhatyorVibhashaSutra : KrtAffixSutra(
    "3.1.139", "ददातिदधात्योर्विभाषा",
    "उपसर्गरहित दा और धा से विकल्प से श होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("श", "ण"), bars = setOf("3.1.141"),
) {
    override fun applies(it: KrtAsk) = it.upapada == null && it.id in setOf("03.0010", "03.0011") && it.pres.isEmpty()
}
