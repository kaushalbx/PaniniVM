package dev.panini.ashtadhyayi.vartika.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.1.156: त्यादायनि, यादायनि, तादायनि, beside त्याद. */
object TyadadinamVaPhinVartika : TaddhitaAffixSutra(
    "vartika:4.1.156:tyadadinam-va-phin", "त्यदादीनां वा फिञ् वक्तव्यः",
    "त्यद् आदि से अपत्य अर्थ में फिञ् विकल्प से होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("फिञ्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("त्यद्", "यद्", "तद्")
}
