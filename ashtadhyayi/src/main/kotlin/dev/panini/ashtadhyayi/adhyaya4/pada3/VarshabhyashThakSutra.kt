package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.18 वर्षाभ्यष्ठक्: वार्षिकं वासः. */
object VarshabhyashThakSutra : TaddhitaAffixSutra(
    "4.3.18", "वर्षाभ्यष्ठक्",
    "वर्षा से शैषिक अर्थों में ठक् होता है।",
    TaddhitaArtha.shaishika, listOf("ठक्"), blocks = setOf("4.3.16"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वर्षा")
}
