package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.112 सिचो यङि: before यङ् the स् of सिच् never becomes ष्: अभिसेसिच्यते.
 */
internal object SicoYangiSutra : ShatvaPratishedhaSutra("8.3.112", "सिचो यङि",
    "यङ् परे रहते सिच् धातु के सकार को षकार नहीं होता, जैसे अभिसेसिच्यते।", 830112) {
    override fun forbids(state: DerivationState, term: DerivationTerm, index: Int): Boolean {
        if (term.rootUpadesha() != "षिचँ") return false
        val prior = state.previousTerm(term) ?: return false
        if (prior.id != "abhyasa" && !state.isUpasarga(prior)) return false
        return state.allEffectiveTerms.any { it.upadesha == "यङ्" } || term.beginsWith("सेसिच्य") || term.beginsWith("सेसिच्य", from = 1)
    }
}
