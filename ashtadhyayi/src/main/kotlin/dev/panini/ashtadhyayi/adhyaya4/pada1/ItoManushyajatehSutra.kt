package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.65 इतो मनुष्यजातेः: अवन्ती, कुन्ती, दाक्षी; also any stem in इञ् (सौतङ्गमी). */
object ItoManushyajatehSutra : StriAffixSutra(
    "4.1.65", "इतो मनुष्यजातेः",
    "इकारान्त मनुष्यजातिवाचक से ङीष् होता है।",
    "ङीष्",
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.varnas.lastOrNull() == Svara.I && (state.says(DerivationalEnvironment.JATI) && state.says(DerivationalEnvironment.MANUSHYA) || stem.madeWith("इञ्"))
}
