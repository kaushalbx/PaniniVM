package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.160 प्राचामवृद्धात् फिन् बहुलम्: ग्लुचुकायनि, ग्लौचुकि. */
object PracamavrddhatPhinSutra : TaddhitaAffixSutra(
    "4.1.160", "प्राचामवृद्धात् फिन् बहुलम्",
    "ग्लुचुक, अहिचुम्बक से प्रकृत अर्थ में फिन् विकल्प से होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("फिन्"), vibhasha = true, blocks = setOf("4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ग्लुचुक", "अहिचुम्बक")
}
