package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.94: अवान्तरदीक्षिन्, तिलव्रतिन्. */
object AvantaradikshadibhyoDinihVartika : TaddhitaAffixSutra(
    "vartika:5.1.94:avantaradikshadibhyo-dinih", "अवान्तरदीक्षादिभ्यो डिनिर्वक्तव्यः",
    "अवान्तरदीक्षा आदि से उसका आचरण करने वाले के अर्थ में डिनि होता है।",
    setOf(DerivationalMeaning.BRAHMACARYA), listOf("डिनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अवान्तरदीक्षा", "तिलव्रत")
}
