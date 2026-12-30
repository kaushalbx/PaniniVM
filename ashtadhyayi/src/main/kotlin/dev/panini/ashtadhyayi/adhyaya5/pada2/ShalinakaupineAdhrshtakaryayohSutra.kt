package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.20 शालीनकौपीने अधृष्टाकार्ययोः: शालीन, कौपीन. */
object ShalinakaupineAdhrshtakaryayohSutra : TaddhitaAffixSutra(
    "5.2.20", "शालीनकौपीने अधृष्टाकार्ययोः",
    "शालाप्रवेशन, कूपावतार से सूत्र के अर्थ में खञ् होता है।",
    setOf(DerivationalMeaning.ADHRSHTA_AKARYA), listOf("खञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शालाप्रवेशन", "कूपावतार")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "शालाप्रवेशन" -> state.stemBecomes(stem, "शाला")
        "कूपावतार" -> state.stemBecomes(stem, "कूप")
        else -> state
    }
}
