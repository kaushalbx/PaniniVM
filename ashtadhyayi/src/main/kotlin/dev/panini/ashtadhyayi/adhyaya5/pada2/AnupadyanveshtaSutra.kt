package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.90 अनुपद्यन्वेष्टा: अनुपदिन्. */
object AnupadyanveshtaSutra : TaddhitaAffixSutra(
    "5.2.90", "अनुपद्यन्वेष्टा",
    "अनुपद से खोजने वाले के अर्थ में इनि होता है।",
    setOf(DerivationalMeaning.ANVESHTR), listOf("इनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अनुपद")
}
