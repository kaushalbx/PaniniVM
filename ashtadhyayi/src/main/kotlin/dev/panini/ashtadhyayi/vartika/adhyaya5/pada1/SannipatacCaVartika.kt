package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.38: सान्निपातिक. */
object SannipatacCaVartika : TaddhitaAffixSutra(
    "vartika:5.1.38:sannipatac-ca", "सन्निपाताच्चेति वक्तव्यम्",
    "सन्निपात से उसके निमित्त अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.NIMITTA), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सन्निपात", "संनिपात")
}
