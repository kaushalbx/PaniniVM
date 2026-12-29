package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.6 दिक्पूर्वपदाट्ठञ् च: पौर्वार्धिक, पूर्वार्ध्य, दाक्षिणार्धिक, दक्षिणार्ध्य. */
object DikpurvapadatthanSutra : TaddhitaAffixSutra(
    "4.3.6", "दिक्पूर्वपदाट्ठञ् च",
    "पूर्वार्ध, दक्षिणार्ध से शैषिक अर्थ में ठञ् और यत् होता है।",
    TaddhitaArtha.shaishika, listOf("ठञ्", "यत्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पूर्वार्ध", "दक्षिणार्ध")
}
