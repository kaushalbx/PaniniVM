package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.37 ओषधेरजातौ: औषध. */
object OshadherAjatauSutra : TaddhitaAffixSutra(
    "5.4.37", "ओषधेरजातौ",
    "ओषधि से, जाति का नाम न हो तो, स्वार्थ में अण् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ओषधि")
}
