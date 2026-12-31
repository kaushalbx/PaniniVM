package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.115 सोढः: the स् of सह् that has become सोढ् never becomes ष्: परिसोढः.
 */
internal object SodhahSutra : ShatvaPratishedhaSutra("8.3.115", "सोढः",
    "सोढ् रूप बने सह् धातु के सकार को षकार नहीं होता, जैसे परिसोढः।", 830115) {
    override fun forbids(state: DerivationState, term: DerivationTerm, index: Int): Boolean =
        state.upasargaVerb(term, setOf("षहँ")) && term.textFrom(index).let { it.startsWith("सोढ") || it.startsWith("सढ्") } // परि + सढ् + त on its way to सोढ
}
