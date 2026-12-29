package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.17 अभ्यमित्राच्छ च: अभ्यमित्रीय, अभ्यमित्र्य, अभ्यमित्रीण. */
object AbhyamitracChaCaSutra : TaddhitaAffixSutra(
    "5.2.17", "अभ्यमित्राच्छ च",
    "अभ्यमित्र से छ, यत् और ख होते हैं।",
    setOf(DerivationalMeaning.GAMIN), listOf("छ", "यत्", "ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अभ्यमित्र")
}
