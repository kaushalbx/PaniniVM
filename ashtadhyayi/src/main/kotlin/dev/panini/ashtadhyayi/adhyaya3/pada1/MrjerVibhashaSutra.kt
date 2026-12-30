package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.113 मृजेर्विभाषा: परिमृज्यः, परिमार्ग्यः. */
object MrjerVibhashaSutra : KrtAffixSutra(
    "3.1.113", "मृजेर्विभाषा",
    "मृज् से विकल्प से क्यप् होता है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("क्यप्"), vibhasha = true, bars = setOf("3.1.110"),
) {
    override fun applies(it: KrtAsk) = it.root("मृज्") && !it.nic
}
