package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.34 विनयादिभ्यष्ठक्: वैनयिक, सामयिक, औपयिक. */
object VinayadibhyashThakSutra : TaddhitaAffixSutra(
    "5.4.34", "विनयादिभ्यष्ठक्",
    "विनय आदि से स्वार्थ में ठक् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(199)
}
