package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.122: शृङ्गारक, वृन्दारक. */
object ShrngavrndabhyamArakanVartika : TaddhitaAffixSutra(
    "vartika:5.2.122:shrnga-vrndabhyam-arakan", "शृङ्गवृन्दाभ्यामारकन् वक्तव्यः",
    "शृङ्ग और वृन्द से मत्वर्थ में आरकन् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("आरकन्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शृङ्ग", "वृन्द")
}
