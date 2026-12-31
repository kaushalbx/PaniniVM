package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.2.36: अविसोढ, अविदूस, अविमरीस, the milk of a ewe. */
object AverDugdheVartika : TaddhitaAffixSutra(
    "vartika:4.2.36:aver-dugdhe", "अवेर्दुग्धे सोढदूसमरीसचो वक्तव्याः",
    "अवि से दूध के अर्थ में सोढच्, दूसच् और मरीसच् होते हैं।",
    setOf(DerivationalMeaning.DUGDHA), listOf("सोढच्", "दूसच्", "मरीसच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अवि")
}
