package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.85 मातुःपितुर्भ्यामन्यतरस्याम्: in the aluk compound the स् of स्वसृ after मातुः and पितुः optionally becomes ष्: मातुःष्वसा / मातुःस्वसा.
 */
internal object MatuhpiturbhyamAnyatarasyamSutra : ShatvaSutra("8.3.85", "मातुःपितुर्भ्यामन्यतरस्याम्",
    "अलुक् समास में मातुः और पितुः के बाद स्वसृ के सकार को विकल्प से षकार होता है, जैसे मातुःष्वसा, मातुःस्वसा।", 830085, vibhasha = true) {
    override fun site(state: DerivationState): SaSite? =
        state.padadiSa(named("मातुः", "मातुर्", "मातुस्", "पितुः", "पितुर्", "पितुस्"), startsWithAny("स्वस"), compound = true, upasarga = false)
}
