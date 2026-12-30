package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.22 समूहवच्च बहुषु: मौदकिक, मोदकमय, शाष्कुलिक, शष्कुलीमय. */
object SamuhavaccaBahushuSutra : TaddhitaAtideshaSutra(
    "5.4.22", "समूहवच्च बहुषु",
    "सब शब्दों में यह अर्थ दूसरे अर्थ के समान माना जाता है, विकल्प से।",
    setOf(DerivationalMeaning.PRAKRTAVACANA), DerivationalMeaning.SAMUHA, vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = true && state.says(DerivationalEnvironment.BAHUSHU)
}
