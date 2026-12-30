package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.128 मत्वर्थे मासतन्वोः: नभस्य, सहस्य, तपस्य, ओजस्य. */
object MatvartheMasatanvohSutra : TaddhitaAffixSutra(
    "4.4.128", "मत्वर्थे मासतन्वोः",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("यत्"), blocks = setOf("5.2.94", "5.2.102", "5.2.103", "5.2.107", "5.2.115", "5.2.121", "5.2.122"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.CHANDAS) && state.says(DerivationalEnvironment.MASA_TANU)
}
