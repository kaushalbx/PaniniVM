package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.35: अध्यर्धशत्य or अध्यर्धशत, पञ्चशत्य or पञ्चशत. */
object ShatacCetiVartika : TaddhitaAffixSutra(
    "vartika:5.1.35:shatac-ca", "शताच्चेति वक्तव्यम्",
    "अध्यर्ध और द्विगु पूर्वपद वाले शत से यत् विकल्प से होता है।",
    TaddhitaArtha.arhiya, listOf("यत्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isAdhyardhaOrDvigu(state) && stem.endsWith("शत")
}
