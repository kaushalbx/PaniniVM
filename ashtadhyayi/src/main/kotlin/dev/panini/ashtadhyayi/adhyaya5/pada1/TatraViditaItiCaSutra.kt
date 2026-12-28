package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.43 तत्र विदित इति च: सार्वभौम, पार्थिव. */
object TatraViditaItiCaSutra : TaddhitaAffixSutra(
    "5.1.43", "तत्र विदित इति च",
    "सर्वभूमि से अण् और पृथिवी से अञ् उसमें विदित अर्थ में होते हैं।",
    setOf(DerivationalMeaning.VIDITA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सर्वभूमि", "पृथिवी")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.isIn("पृथिवी")) "अञ्" else "अण्")
}
