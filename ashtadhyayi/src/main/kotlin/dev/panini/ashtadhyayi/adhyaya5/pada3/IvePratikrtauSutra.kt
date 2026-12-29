package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.96 इवे प्रतिकृतौ: अश्वक, the image of a horse, गर्दभक. */
object IvePratikrtauSutra : TaddhitaAffixSutra(
    "5.3.96", "इवे प्रतिकृतौ",
    "उसकी प्रतिमा के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.PRATIKRTI), listOf("कन्"), general = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = !stem.inGana(190)
}
