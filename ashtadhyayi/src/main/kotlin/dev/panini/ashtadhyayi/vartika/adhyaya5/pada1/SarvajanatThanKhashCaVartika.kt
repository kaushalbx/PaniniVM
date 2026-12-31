package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.9: सार्वजनिक, सर्वजनीन, good for all people. */
object SarvajanatThanKhashCaVartika : TaddhitaAffixSutra(
    "vartika:5.1.9:sarvajanat-than-khash-ca", "सर्वजनाट् ठञ् खश्च",
    "सर्वजन से उसके लिए हितकर अर्थ में ठञ् और ख होते हैं।",
    setOf(DerivationalMeaning.HITA), listOf("ठञ्", "ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सर्वजन")
}
