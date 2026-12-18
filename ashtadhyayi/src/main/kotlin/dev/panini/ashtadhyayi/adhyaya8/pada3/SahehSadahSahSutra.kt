package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.56 सहेः साडः सः: the स् of सह् that has become साड् turns into ष्, after any sound (the rule stands before 8.3.57 इण्कोः): तुराषाट्.
 */
internal object SahehSadahSahSutra : ShatvaSutra("8.3.56", "सहेः साडः सः",
    "साड् रूप बने सह् धातु के सकार को षकार होता है, जैसे तुराषाट्, जलाषाट्।", 830056) {
    override fun site(state: DerivationState): SaSite? =
        state.padadiSa({ true }, startsWithAny("साड", "साट", "साढ"), compound = true, upasarga = true)
}
