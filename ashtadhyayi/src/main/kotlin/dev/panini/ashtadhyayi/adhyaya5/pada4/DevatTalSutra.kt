package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.27 देवात्तल्: देवता. */
object DevatTalSutra : TaddhitaAffixSutra(
    "5.4.27", "देवात्तल्",
    "देव से स्वार्थ में तल् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("तल्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("देव")
}
