package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.11 अवारपारात्यन्तानुकामं गामी: अवारपारीण, अत्यन्तीन, अनुकामीन. */
object AvaraparatyantaSutra : TaddhitaAffixSutra(
    "5.2.11", "अवारपारात्यन्तानुकामं गामी",
    "अवारपार, अत्यन्त और अनुकाम से जाने वाले के अर्थ में ख होता है।",
    setOf(DerivationalMeaning.GAMIN), listOf("ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अवारपार", "अत्यन्त", "अनुकाम")
}
