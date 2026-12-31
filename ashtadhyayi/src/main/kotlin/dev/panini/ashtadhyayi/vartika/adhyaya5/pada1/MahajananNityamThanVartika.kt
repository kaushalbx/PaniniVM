package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.9: माहाजनिक. */
object MahajananNityamThanVartika : TaddhitaAffixSutra(
    "vartika:5.1.9:mahajanan-nityam-than", "महाजनान्नित्यं ठञ् वक्तव्यः",
    "महाजन से उसके लिए हितकर अर्थ में नित्य ठञ् होता है।",
    setOf(DerivationalMeaning.HITA), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("महाजन")
}
