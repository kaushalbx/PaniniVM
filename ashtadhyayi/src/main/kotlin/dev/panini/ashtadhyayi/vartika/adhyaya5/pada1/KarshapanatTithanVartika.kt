package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.25: कार्षापणिक, bought for a kārṣāpaṇa. */
object KarshapanatTithanVartika : TaddhitaAffixSutra(
    "vartika:5.1.25:karshapanat-tithan", "कार्षापणाट् टिठन् वक्तव्यः",
    "कार्षापण से क्रीत अर्थ में टिठन् होता है।",
    setOf(DerivationalMeaning.KRITA), listOf("टिठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कार्षापण")
}
