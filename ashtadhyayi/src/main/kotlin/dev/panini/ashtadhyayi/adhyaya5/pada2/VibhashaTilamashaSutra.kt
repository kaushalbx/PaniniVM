package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.4 विभाषा तिलमाषोमाभङ्गाणुभ्यः: तिल्य / तैलीन, माष्य / माषीण. */
object VibhashaTilamashaSutra : TaddhitaAffixSutra(
    "5.2.4", "विभाषा तिलमाषोमाभङ्गाणुभ्यः",
    "तिल, माष, उमा, भङ्गा और अणु से खेत के अर्थ में यत् विकल्प से होता है।",
    setOf(DerivationalMeaning.BHAVANA_KSHETRA), listOf("यत्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("तिल", "माष", "उमा", "भङ्गा", "अणु")
}
