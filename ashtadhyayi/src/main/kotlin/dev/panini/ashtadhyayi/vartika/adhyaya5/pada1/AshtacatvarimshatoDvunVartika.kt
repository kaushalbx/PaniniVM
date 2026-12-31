package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.94: अष्टाचत्वारिंशक, अष्टाचत्वारिंशिन्. */
object AshtacatvarimshatoDvunVartika : TaddhitaAffixSutra(
    "vartika:5.1.94:ashtacatvarimshato-dvun", "अष्टाचत्वारिंशतो ड्वुंश्च डिनिश्च वक्तव्यः",
    "अष्टाचत्वारिंशत् से उसका आचरण करने वाले के अर्थ में ड्वुन् और डिनि होते हैं।",
    setOf(DerivationalMeaning.BRAHMACARYA), listOf("ड्वुन्", "डिनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अष्टाचत्वारिंशत्")
}
