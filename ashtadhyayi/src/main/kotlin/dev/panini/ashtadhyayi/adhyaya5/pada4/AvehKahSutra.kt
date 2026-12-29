package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.28 अवेः कः: अविक. */
object AvehKahSutra : TaddhitaAffixSutra(
    "5.4.28", "अवेः कः",
    "अवि से स्वार्थ में क होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("क"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अवि")
}
