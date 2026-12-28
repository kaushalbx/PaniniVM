package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.127 अर्शआदिभ्योऽच्: अर्शस, उरस. */
object ArshaadibhyoAcSutra : TaddhitaAffixSutra(
    "5.2.127", "अर्शआदिभ्योऽच्",
    "अर्शआदि से मत्वर्थ में अच् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("अच्"), vibhasha = true, blocks = setOf("5.2.115", "5.2.121"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(185) || stem.isIn("अर्शस्", "उरस्")
}
