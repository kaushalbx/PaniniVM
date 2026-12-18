package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.81 भीरोः स्थानम्: in a compound the स् of स्थान after भीरु becomes ष्: भीरुष्ठानम्.
 */
internal object BhirohSthanamSutra : ShatvaSutra("8.3.81", "भीरोः स्थानम्",
    "समास में भीरु के बाद स्थान के सकार को षकार होता है, जैसे भीरुष्ठानम्।", 830081) {
    override fun site(state: DerivationState): SaSite? =
        state.padadiSa(named("भीरु"), startsWithAny("स्थान"), compound = true, upasarga = false)
}
