package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.25: अर्धिक, bought for a half. */
object ArdhacCaVartika : TaddhitaAffixSutra(
    "vartika:5.1.25:ardhac-ca", "अर्धाच्चेति वक्तव्यम्",
    "अर्ध से क्रीत अर्थ में टिठन् होता है।",
    setOf(DerivationalMeaning.KRITA), listOf("टिठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अर्ध")
}
