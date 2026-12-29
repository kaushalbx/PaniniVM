package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.84 विदूराञ्ञ्यः: वैदूर्य. */
object VidurannyahSutra : TaddhitaAffixSutra(
    "4.3.84", "विदूराञ्ञ्यः",
    "विदूर से प्रकृत अर्थ में ञ्य होता है।",
    setOf(DerivationalMeaning.PRABHAVATI), listOf("ञ्य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("विदूर")
}
