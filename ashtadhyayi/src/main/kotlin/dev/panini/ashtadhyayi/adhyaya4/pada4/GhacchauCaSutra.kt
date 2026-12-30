package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.117 घच्छौ च. */
object GhacchauCaSutra : TaddhitaAffixSutra(
    "4.4.117", "घच्छौ च",
    "अग्र से सूत्र के अर्थ में घ और छ और घन् होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("घ", "छ", "घन्"), blocks = setOf("4.4.110", "4.3.23"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अग्र") && state.says(DerivationalEnvironment.CHANDAS)
}
