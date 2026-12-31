package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.60: और्ध्वंदमिक. */
object UrdhvamdamacCaThanVartika : TaddhitaAffixSutra(
    "vartika:4.3.60:urdhvamdamat", "ऊर्ध्वंदमाच्च ठञ् वक्तव्यः",
    "ऊर्ध्वंदम से वहाँ होने वाला अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ऊर्ध्वंदम", "ऊर्ध्वन्दम")
}
