package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.31 अ च: अमावास्य, अमावास्यक, आमावास्य. */
object ACaSutra : TaddhitaAffixSutra(
    "4.3.31", "अ च",
    "अमावास्या से सूत्र के अर्थ में अ विकल्प से होता है।",
    setOf(DerivationalMeaning.JATA), listOf("अ"), vibhasha = true, blocks = setOf("4.3.30", "4.2.114", "4.3.11", "4.3.16"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अमावास्या")
}
