package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.130 ओजसोऽहनि यत्खौ: ओजस्य, ओजसीन. */
object OjasohaniYatkhauSutra : TaddhitaAffixSutra(
    "4.4.130", "ओजसोऽहनि यत्खौ",
    "ओजस् से सूत्र के अर्थ में यत् और ख होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("यत्", "ख"), blocks = setOf("4.4.128", "5.2.94", "5.2.102", "5.2.103", "5.2.107", "5.2.115", "5.2.121", "5.2.122"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ओजस्") && state.says(DerivationalEnvironment.AHNI)
}
