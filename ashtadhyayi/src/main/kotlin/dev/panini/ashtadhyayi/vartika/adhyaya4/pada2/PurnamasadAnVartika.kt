package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.2.35: पौर्णमासी, the lunar day on which that rite is held. */
object PurnamasadAnVartika : TaddhitaAffixSutra(
    "vartika:4.2.35:purnamasad-an", "पूर्णमासादण् वक्तव्यः",
    "पूर्णमास से वह इसमें होता है अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.ASMIN_VARTATE), listOf("अण्"), ungoverned = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पूर्णमास")
}
