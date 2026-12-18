package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.117 सुनोतेः स्यसनोः: before स्य and सन् the स् of सु never becomes ष्: अभिसोष्यति, अभ्यसोष्यत्, अभिसुसूषति.
 */
internal object SunotehSyasanohSutra : ShatvaPratishedhaSutra("8.3.117", "सुनोतेः स्यसनोः",
    "स्य और सन् परे रहते सु धातु के सकार को षकार नहीं होता, जैसे अभिसोष्यति, अभिसुसूषति।", 830117) {
    override fun forbids(state: DerivationState, term: DerivationTerm, index: Int): Boolean =
        state.upasargaVerb(term, setOf("षुञ्")) &&
            listOf(0, 1).any { at -> term.beginsWith("सोष्य", at) || term.beginsWith("सुसूष", at) }
}
