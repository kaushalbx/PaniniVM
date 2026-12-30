package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.107 कपिबोधादाङ्गिरसे: काप्य, बौध्य, बौधि. */
object KapibodhadangiraseSutra : TaddhitaAffixSutra(
    "4.1.107", "कपिबोधादाङ्गिरसे",
    "कपि, बोध से सूत्र के अर्थ में यञ् होता है।",
    setOf(DerivationalMeaning.GOTRA), listOf("यञ्"), blocks = setOf("4.1.92", "4.1.95", "4.1.105", "4.1.122"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कपि", "बोध") && state.says(DerivationalEnvironment.GOTRA_VISHESHA)
}
