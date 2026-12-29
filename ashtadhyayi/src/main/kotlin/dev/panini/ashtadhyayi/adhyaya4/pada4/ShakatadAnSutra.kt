package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.80 शकटादण्: शाकट. */
object ShakatadAnSutra : TaddhitaAffixSutra(
    "4.4.80", "शकटादण्",
    "शकट से वहति अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.VAHATI), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शकट")
}
