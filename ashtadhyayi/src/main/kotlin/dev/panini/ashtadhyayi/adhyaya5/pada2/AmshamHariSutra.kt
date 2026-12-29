package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.69 अंशं हारी: अंशक, an heir. */
object AmshamHariSutra : TaddhitaAffixSutra(
    "5.2.69", "अंशं हारी",
    "अंश से उसे लेने वाले के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.HARIN), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अंश")
}
