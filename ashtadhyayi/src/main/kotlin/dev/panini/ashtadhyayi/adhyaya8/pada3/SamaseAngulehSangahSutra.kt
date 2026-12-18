package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.80 समासेऽङ्गुलेः सङ्गः: in a compound the स् of सङ्ग after अङ्गुलि becomes ष्: अङ्गुलिषङ्गः.
 */
internal object SamaseAngulehSangahSutra : ShatvaSutra("8.3.80", "समासेऽङ्गुलेः सङ्गः",
    "समास में अङ्गुलि के बाद सङ्ग के सकार को षकार होता है, जैसे अङ्गुलिषङ्गः।", 830080) {
    override fun site(state: DerivationState): SaSite? =
        state.padadiSa(named("अङ्गुलि"), startsWithAny("सङ्ग"), compound = true, upasarga = false)
}
