package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.123 ऊर्णाया युस्: ऊर्णायु. */
object UrnayaYusSutra : TaddhitaAffixSutra(
    "5.2.123", "ऊर्णाया युस्",
    "ऊर्णा से मत्वर्थ में युस् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("युस्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ऊर्णा")
}
