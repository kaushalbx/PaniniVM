package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.44 लोकसर्वलोकाट्ठञ्: लौकिक, सार्वलौकिक (7.3.20). */
object LokasarvalokatThanSutra : TaddhitaAffixSutra(
    "5.1.44", "लोकसर्वलोकाट्ठञ्",
    "लोक और सर्वलोक से विदित अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.VIDITA), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("लोक", "सर्वलोक")
}
