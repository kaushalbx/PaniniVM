package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.27 दामहायनान्ताच्च: द्विदाम्नी, and of age द्विहायनी, त्रिहायणी, with ण after त्रि and चतुर्; a hall is द्विहायना. */
object DamahayanantacCaSutra : StriAffixSutra(
    "4.1.27", "दामहायनान्ताच्च",
    "संख्यादि बहुव्रीहि के अन्त में दामन् या (वयस् में) हायन हो तो ङीप् होता है।",
    "ङीप्", blocks = setOf("4.1.4", "4.1.5", "4.1.11", "4.1.12", "4.1.13", "4.1.28"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.BAHUVRIHI) && stem.purvapadaUpadesha in setOf("द्वि", "त्रि", "चतुर्", "पञ्चन्", "षष्", "सप्तन्", "अष्टन्", "नवन्", "दशन्", "द्विविध", "त्रिविध") &&
            (stem.headIs("दामन्") || stem.headIs("हायन") && state.says(DerivationalEnvironment.VAYAS))

    override fun shape(state: DerivationState, stem: DerivationTerm) =
        if (stem.headIs("हायन") && stem.purvapadaUpadesha in setOf("त्रि", "चतुर्")) state.stemBecomes(stem, stem.varnas.dropLast(2) + Vyanjana.NNA + Svara.A) else state
}
