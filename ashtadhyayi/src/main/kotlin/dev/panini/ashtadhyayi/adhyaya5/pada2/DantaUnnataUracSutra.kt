package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.106 दन्त उन्नत उरच्: दन्तुर. */
object DantaUnnataUracSutra : TaddhitaAffixSutra(
    "5.2.106", "दन्त उन्नत उरच्",
    "उन्नत दन्त से मत्वर्थ में उरच् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("उरच्"), blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("दन्त") && state.says(DerivationalEnvironment.UNNATA)
}
