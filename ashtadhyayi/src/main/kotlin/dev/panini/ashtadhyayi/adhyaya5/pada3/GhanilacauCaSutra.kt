package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.79 घनिलचौ च: देविय, देविल, देविक, देवदत्तक, यज्ञिय, यज्ञिल. */
object GhanilacauCaSutra : TaddhitaAffixSutra(
    "5.3.79", "घनिलचौ च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में घन् और इलच् विकल्प से होता है।",
    setOf(DerivationalMeaning.ANUKAMPA, DerivationalMeaning.NITI), listOf("घन्", "इलच्"), vibhasha = true, blocks = setOf("5.3.78"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.svaraCount() > 2 && state.says(DerivationalEnvironment.MANUSHYA_NAMAN)
}
