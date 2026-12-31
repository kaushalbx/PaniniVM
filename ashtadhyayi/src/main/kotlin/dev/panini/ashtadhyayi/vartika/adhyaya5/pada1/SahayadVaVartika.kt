package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.132: साहायक, beside साहाय्य. */
object SahayadVaVartika : TaddhitaAffixSutra(
    "vartika:5.1.132:sahayad-va", "सहायाद् वेति वक्तव्यम्",
    "सहाय से भाव-कर्म अर्थ में वुञ् विकल्प से होता है।",
    setOf(DerivationalMeaning.TASYA_BHAVA), listOf("वुञ्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सहाय")
}
