package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.7 ग्रामजनपदैकदेशादञ्ठञौ: पौर्वार्ध, पौर्वार्धिक, दाक्षिणार्ध, दाक्षिणार्धिक. */
object GramajanapadaikadeshadanthanauSutra : TaddhitaAffixSutra(
    "4.3.7", "ग्रामजनपदैकदेशादञ्ठञौ",
    "पूर्वार्ध, दक्षिणार्ध से सूत्र के अर्थ में अञ् और ठञ् होता है।",
    TaddhitaArtha.shaishika, listOf("अञ्", "ठञ्"), blocks = setOf("4.3.6", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पूर्वार्ध", "दक्षिणार्ध") && state.says(DerivationalEnvironment.EKADESHA)
}
