package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.58: पञ्चदशिन्, त्रिंशिन्, the half-months and months of the Veda. */
object ShanshatorDinishChandasiVartika : TaddhitaAffixSutra(
    "vartika:5.1.58:shan-shator-dinih", "शन्शतोर्डिनिश्छन्दसि",
    "वेद में शन् और शत् से अन्त होने वाली संख्या से परिमाण अर्थ में डिनि होता है।",
    setOf(DerivationalMeaning.ASYA_PARIMANA), listOf("डिनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.CHANDAS) && (stem.endsWith("शन्") || stem.endsWith("शत्"))
}
