package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.129 मधोर्ञ च: माधव, मधव्य. */
object MadhornaCaSutra : TaddhitaAffixSutra(
    "4.4.129", "मधोर्ञ च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ञ और यत् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("ञ", "यत्"), blocks = setOf("5.2.94", "5.2.102", "5.2.103", "5.2.107", "5.2.115", "5.2.121", "5.2.122", "4.4.128"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मधु") && state.says(DerivationalEnvironment.CHANDAS) && state.says(DerivationalEnvironment.MASA_TANU)
}
