package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.30 अमावास्याया वा: अमावास्यक, आमावास्य. */
object AmavasyayaVaSutra : TaddhitaAffixSutra(
    "4.3.30", "अमावास्याया वा",
    "अमावास्या से प्रकृत अर्थ में वुन् विकल्प से होता है।",
    setOf(DerivationalMeaning.JATA), listOf("वुन्"), vibhasha = true, blocks = setOf("4.2.114", "4.3.11", "4.3.16", "4.3.25"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अमावास्या")
}
