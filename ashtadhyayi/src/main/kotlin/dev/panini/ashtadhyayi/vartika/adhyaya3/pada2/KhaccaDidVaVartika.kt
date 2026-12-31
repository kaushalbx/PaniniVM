package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.2.38: विहंग, beside विहंगम. */
object KhaccaDidVaVartika : KrtAffixSutra(
    "vartika:3.2.38:khacca-did-va", "खच्च डिद् वा वक्तव्यः",
    "गम् से होने वाला खच् विकल्प से डित् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खच्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.up("विहायस्") && it.root("गम्")

    override fun upapadaForm(ask: KrtAsk): String? = "विहम्"

    /** Before a डित् affix the टि goes (6.4.143). */
    override fun rootForm(ask: KrtAsk): String? = "ग्"
}
