package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.49 प्रागेकादशभ्योऽछन्दसि: पञ्चम, सप्तम, नवम, दशम. */
object PragekadashabhyochandasiSutra : TaddhitaAffixSutra(
    "5.3.49", "प्रागेकादशभ्योऽछन्दसि",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अन् होता है।",
    setOf(DerivationalMeaning.PURANA_BHAGA), listOf("अन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("चतुर्थ", "पञ्चम", "सप्तम", "नवम", "दशम") && !state.says(DerivationalEnvironment.CHANDAS)
}
