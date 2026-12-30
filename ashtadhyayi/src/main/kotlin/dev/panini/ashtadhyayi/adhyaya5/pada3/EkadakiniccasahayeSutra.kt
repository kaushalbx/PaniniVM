package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.52 एकादाकिनिच्चासहाये: एकाकिन्, एकक, एक. */
object EkadakiniccasahayeSutra : TaddhitaAffixSutra(
    "5.3.52", "एकादाकिनिच्चासहाये",
    "एक से सूत्र के अर्थ में आकिनिच् और कन् होता है।",
    setOf(DerivationalMeaning.ASAHAYA), listOf("आकिनिँच्", "कन्"), lukToo = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("एक")

    override fun loses(affix: DerivationTerm) = affix.upadesha == "कन्"
}
