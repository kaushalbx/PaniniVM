package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.98 वासुदेवार्जुनाभ्यां वुन्: वासुदेवक, अर्जुनक. */
object VasudevarjunabhyamSutra : TaddhitaAffixSutra(
    "4.3.98", "वासुदेवार्जुनाभ्यां वुन्",
    "वासुदेव, अर्जुन से वह इसकी भक्ति है के अर्थ में वुन् होता है।",
    setOf(DerivationalMeaning.BHAKTI), listOf("वुन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वासुदेव", "अर्जुन")
}
