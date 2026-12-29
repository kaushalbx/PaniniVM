package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.70 पौरोडाशपुरोडाशात् ष्ठन्: पौरोडाशिक, पुरोडाशिक. */
object PaurodashapurodashatSutra : TaddhitaAffixSutra(
    "4.3.70", "पौरोडाशपुरोडाशात् ष्ठन्",
    "पौरोडाश, पुरोडाश से प्रकृत अर्थ में ष्ठन् होता है।",
    setOf(DerivationalMeaning.VYAKHYANA), listOf("ष्ठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पौरोडाश", "पुरोडाश")
}
