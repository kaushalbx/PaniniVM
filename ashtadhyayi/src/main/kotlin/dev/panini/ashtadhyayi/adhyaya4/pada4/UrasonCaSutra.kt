package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.94 उरसोऽण् च: औरस, उरस्य. */
object UrasonCaSutra : TaddhitaAffixSutra(
    "4.4.94", "उरसोऽण् च",
    "उरस् से उससे निर्मित के अर्थ में अण् और यत् होता है।",
    setOf(DerivationalMeaning.NIRMITA), listOf("अण्", "यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("उरस्")
}
