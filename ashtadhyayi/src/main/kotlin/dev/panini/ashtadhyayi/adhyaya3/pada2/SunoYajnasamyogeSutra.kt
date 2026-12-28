package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.132 सुञो यज्ञसंयोगे: सुन्वत्. */
object SunoYajnasamyogeSutra : KrtAffixSutra(
    "3.2.132", "सुञो यज्ञसंयोगे",
    "यज्ञ-संयोग में सु से शतृ होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("शतृँ"),
) {
    override fun applies(it: KrtAsk) = it.says(YAJNA_SAMYOGA) && it.root("सु")
}
