package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.84 मातृपितृभ्यां स्वसा: in a compound the स् of स्वसृ after मातृ and पितृ becomes ष्: मातृष्वसा, पितृष्वसा.
 */
internal object MatrpitrbhyamSvasaSutra : ShatvaSutra("8.3.84", "मातृपितृभ्यां स्वसा",
    "समास में मातृ और पितृ के बाद स्वसृ के सकार को षकार होता है, जैसे मातृष्वसा, पितृष्वसा।", 830084) {
    override fun site(state: DerivationState): SaSite? =
        state.padadiSa(named("मातृ", "पितृ"), startsWithAny("स्वस"), compound = true, upasarga = false)
}
