package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.16 अध्वनो यत्खौ: अध्वन्य, अध्वनीन. */
object AdhvanoYatkhauSutra : TaddhitaAffixSutra(
    "5.2.16", "अध्वनो यत्खौ",
    "अध्वन् से भली भाँति जाने वाले के अर्थ में यत् और ख होते हैं।",
    setOf(DerivationalMeaning.GAMIN), listOf("यत्", "ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अध्वन्")
}
