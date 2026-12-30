package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.121 युग्यं च पत्रे: युग्यो गौः; otherwise योग्यम्. */
object YugyamCaPattreSutra : KrtAffixSutra(
    "3.1.121", "युग्यं च पत्रे",
    "वाहन अर्थ में युज् से क्यप् और कुत्व निपातित है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("क्यप्"),
) {
    override fun applies(it: KrtAsk) = it.root("युज्") && it.pres.isEmpty() && it.says(DerivationalEnvironment.PATTRA)
    override fun readyForm(ask: KrtAsk) = "युग्य"
}
