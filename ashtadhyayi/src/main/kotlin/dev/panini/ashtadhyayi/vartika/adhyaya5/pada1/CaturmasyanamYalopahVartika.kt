package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.94: चातुर्मासक, चातुर्मासिन्. */
object CaturmasyanamYalopahVartika : TaddhitaAffixSutra(
    "vartika:5.1.94:caturmasyanam-yalopah", "चातुर्मास्यानां यलोपश्च ड्वुंश्च डिनिश्च वक्तव्यः",
    "चातुर्मास्य से उसका आचरण करने वाले के अर्थ में ड्वुन् और डिनि होते हैं और य् का लोप होता है।",
    setOf(DerivationalMeaning.BRAHMACARYA), listOf("ड्वुन्", "डिनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("चातुर्मास्य")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "चातुर्मास")
}
