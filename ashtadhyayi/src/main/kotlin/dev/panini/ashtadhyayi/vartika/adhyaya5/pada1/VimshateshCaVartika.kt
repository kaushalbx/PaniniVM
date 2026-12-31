package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.58: विंशिन्, of the Aṅgirases. */
object VimshateshCaVartika : TaddhitaAffixSutra(
    "vartika:5.1.58:vimshatesh-ca", "विंशतेश्चेति वक्तव्यम्",
    "वेद में विंशति से भी परिमाण अर्थ में डिनि होता है।",
    setOf(DerivationalMeaning.ASYA_PARIMANA), listOf("डिनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.CHANDAS) && stem.isIn("विंशति")
}
