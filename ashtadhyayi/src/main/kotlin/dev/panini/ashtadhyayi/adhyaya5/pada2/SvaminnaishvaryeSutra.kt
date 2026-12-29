package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.126 स्वामिन्नैश्वर्ये: स्वामिन्. */
object SvaminnaishvaryeSutra : TaddhitaAffixSutra(
    "5.2.126", "स्वामिन्नैश्वर्ये",
    "स्व से ऐश्वर्य के अर्थ में स्वामिन् निपातित है।",
    setOf(DerivationalMeaning.AISHVARYA), listOf("आमिनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("स्व")
}
