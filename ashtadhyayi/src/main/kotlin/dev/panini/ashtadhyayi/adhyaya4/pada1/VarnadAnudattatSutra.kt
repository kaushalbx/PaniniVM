package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.39 वर्णादनुदात्तात्तोपधात्तो नः: एनी or एता, हरिणी or हरिता; पिशङ्गी by the vārttika. असित and पलित take टाप् (असिता), and in the Veda क्न (असिक्नी). */
object VarnadAnudattatSutra : StriAffixSutra(
    "4.1.39", "वर्णादनुदात्तात्तोपधात्तो नः",
    "अनुदात्तान्त तकारोपध वर्णवाची से विकल्प से ङीप् और त् को न् होता है।",
    "ङीप्", blocks = setOf("4.1.4", "4.1.40"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.VARNA_VACANA) && stem.endsInA() && (state.says(DerivationalEnvironment.ANUDATTANTA) && stem.upadha() == Vyanjana.TA && !isGrey(stem) || stem.isIn("पिशङ्ग") || isGrey(stem) && state.says(DerivationalEnvironment.CHANDAS))

    private fun isGrey(stem: DerivationTerm) = stem.isIn("असित", "पलित")

    override fun declinable(stem: DerivationTerm, state: DerivationState) = !stem.isIn("पिशङ्ग")

    override fun shape(state: DerivationState, stem: DerivationTerm) = when {
        stem.isIn("पिशङ्ग") -> state
        isGrey(stem) -> state.stemBecomes(stem, stem.varnas.dropLast(2) + Vyanjana.KA + Vyanjana.NA + Svara.A)
        else -> state.stemBecomes(stem, stem.varnas.dropLast(2) + Vyanjana.NA + Svara.A)
    }
}
