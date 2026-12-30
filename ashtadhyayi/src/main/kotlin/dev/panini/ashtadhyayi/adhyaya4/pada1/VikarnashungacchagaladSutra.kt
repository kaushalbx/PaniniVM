package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.117 विकर्णशुङ्गच्छगलाद् वत्सभरद्वाजात्रिषु: वैकर्ण, शौङ्ग, छागल, वैकर्णि. */
object VikarnashungacchagaladSutra : TaddhitaAffixSutra(
    "4.1.117", "विकर्णशुङ्गच्छगलाद् वत्सभरद्वाजात्रिषु",
    "विकर्ण, शुङ्ग, छगल से सूत्र के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("अण्"), blocks = setOf("4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("विकर्ण", "शुङ्ग", "छगल") && state.says(DerivationalEnvironment.GOTRA_VISHESHA)
}
