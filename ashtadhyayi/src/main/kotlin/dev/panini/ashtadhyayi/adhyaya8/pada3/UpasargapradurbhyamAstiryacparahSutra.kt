package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.87 उपसर्गप्रादुर्भ्यामस्तिर्यच्परः: after an इण्-final upasarga or प्रादुस्, the स् of अस् becomes ष् when य or a vowel follows it: अभिषन्ति, निष्यात्, प्रादुःषन्ति.
 */
internal object UpasargapradurbhyamAstiryacparahSutra : ShatvaSutra("8.3.87", "उपसर्गप्रादुर्भ्यामस्तिर्यच्परः",
    "उपसर्ग और प्रादुस् के बाद, य या स्वर परे रहते, अस् धातु के सकार को षकार होता है, जैसे अभिषन्ति, प्रादुःषन्ति, निष्यात्।", 830087) {
    override fun site(state: DerivationState): SaSite? = (0 until state.terms.lastIndex).firstNotNullOfOrNull { i ->
        val prefix = state.terms[i]
        val verb = state.terms[i + 1]
        val after = verb.varnas.getOrNull(1)
        SaSite(verb.id, 0).takeIf {
            (state.isUpasarga(prefix) || prefix.upadesha == "प्रादुस्") && inKuNimitta(prefix) &&
                verb.rootUpadesha() == "असँ" && verb.varnas.firstOrNull() == Vyanjana.SA &&
                (after == Vyanjana.YA || after is Svara)
        }
    }
}
