package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.83 आत्ममाने खश्च: पण्डितमानिन्, दर्शनीयमानिन्. */
object AtmamaneKhashCaSutra : KrtAffixSutra(
    "3.2.83", "आत्ममाने खश्च",
    "अपने को मानने के अर्थ में मन् से खश् और णिनि होते हैं।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खश्", "णिनिँ"), bars = setOf("3.2.82"),
) {
    override fun applies(it: KrtAsk) = it.upapada != null && it.root("मन्") && it.says(ATMAMANA)
}
