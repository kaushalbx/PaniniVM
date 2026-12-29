package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.61 ग्रामात् पर्यनुपूर्वात्: पारिग्रामिक, आनुग्रामिक. */
object GramatParyanupurvatSutra : TaddhitaAffixSutra(
    "4.3.61", "ग्रामात् पर्यनुपूर्वात्",
    "परिग्राम, अनुग्राम से प्रकृत अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("परिग्राम", "अनुग्राम")
}
