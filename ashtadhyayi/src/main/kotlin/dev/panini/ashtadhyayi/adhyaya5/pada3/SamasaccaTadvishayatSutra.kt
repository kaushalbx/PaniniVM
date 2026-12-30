package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.106 समासाच्च तद्विषयात्: काकतालीय, अजाकृपाणीय, अन्धकवर्तकीय. */
object SamasaccaTadvishayatSutra : TaddhitaAffixSutra(
    "5.3.106", "समासाच्च तद्विषयात्",
    "सब शब्दों से सूत्र के अर्थ में छ होता है।",
    setOf(DerivationalMeaning.IVARTHA), listOf("छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = true && state.says(DerivationalEnvironment.SAMASA_IVA)
}
