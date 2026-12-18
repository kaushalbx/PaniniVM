package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.96 विकुशमिपरिभ्यः स्थलम्: the स् of स्थल after वि, कु, शमि, परि becomes ष्: विष्ठलम्, कुष्ठलम्, शमिष्ठलम्, परिष्ठलम्.
 */
internal object VikushamiparibhyahSthalamSutra : ShatvaSutra("8.3.96", "विकुशमिपरिभ्यः स्थलम्",
    "वि, कु, शमि और परि के बाद स्थल के सकार को षकार होता है, जैसे विष्ठलम्, कुष्ठलम्, शमिष्ठलम्, परिष्ठलम्।", 830096) {
    override fun site(state: DerivationState): SaSite? =
        state.padadiSa(named("वि", "कु", "शमि", "परि"), startsWithAny("स्थल"), compound = true, upasarga = true)
}
