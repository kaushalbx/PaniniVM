package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.36 तद्युक्तात्कर्मणोऽण्: कार्मण. */
object TadyuktatKarmanonSutra : TaddhitaAffixSutra(
    "5.4.36", "तद्युक्तात्कर्मणोऽण्",
    "सन्देश के अनुसार किये काम के अर्थ में कर्मन् से अण् होता है।",
    setOf(DerivationalMeaning.VYAHRTARTHA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कर्मन्")
}
