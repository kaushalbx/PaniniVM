package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.67 छन्दसि च: उदक्य, यूप्य, गर्त्य. */
object ChandasiCaP51Sutra : TaddhitaAffixSutra(
    "5.1.67", "छन्दसि च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.ARHATI), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.CHANDAS)
}
