package dev.panini.ashtadhyayi.vartika.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.4.25: नूत्न, नूतन, नवीन. */
object NavasyaNuVartika : TaddhitaAffixSutra(
    "vartika:5.4.25:navasya-nu", "नवस्य नू आदेशस्त्नप्तनप्खाश्च प्रत्ययाः",
    "नव से स्वार्थ में त्नप्, तनप् और ख होते हैं और नव को नू आदेश होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("त्नप्", "तनप्", "ख"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("नव")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "नू")
}
