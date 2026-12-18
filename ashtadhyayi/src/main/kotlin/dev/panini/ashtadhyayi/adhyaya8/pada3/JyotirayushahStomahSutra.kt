package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.83 ज्योतिरायुषः स्तोमः: in a compound the स् of स्तोम after ज्योतिस् and आयुस् becomes ष्: ज्योतिष्टोमः, आयुष्टोमः.
 */
internal object JyotirayushahStomahSutra : ShatvaSutra("8.3.83", "ज्योतिरायुषः स्तोमः",
    "समास में ज्योतिस् और आयुस् के बाद स्तोम के सकार को षकार होता है, जैसे ज्योतिष्टोमः, आयुष्टोमः।", 830083) {
    override fun site(state: DerivationState): SaSite? =
        state.padadiSa(named("ज्योतिस्", "ज्योतिः", "ज्योतिर्", "आयुस्", "आयुः", "आयुर्"), startsWithAny("स्तोम"), compound = true, upasarga = false)
}
