package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.103 युष्मत्तत्ततक्षुःष्वन्तःपादम्: in the Veda, within one pāda, a pada-final स् after इण् or कु becomes ष् before the त-forms of युष्मद् and तद् and before ततक्षुः: त्रिभिष्ट्वम्, अग्निष्टत्.
 */
internal object YushmattattatakshuhshvantahpadamSutra : ShatvaSutra("8.3.103", "युष्मत्तत्ततक्षुःष्वन्तःपादम्",
    "वेद में एक ही पाद के भीतर, युष्मद् और तद् के तकारादि रूप तथा ततक्षुः परे रहते, इण् या कवर्ग के बाद सकार को षकार होता है, जैसे त्रिभिष्ट्वम्, अग्निष्टद्विश्वम्।", 830103) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.CHANDAS !in state.context.environments) null else (0 until state.terms.lastIndex).firstNotNullOfOrNull { i ->
            val left = state.terms[i]
            val right = state.nextSoundedTerm(i) ?: return@firstNotNullOfOrNull null
            SaSite(left.id, left.varnas.lastIndex).takeIf {
                left.varnas.lastOrNull() == Vyanjana.SA && inKuNimitta(left) && right.surface in yushmadTad
            }
        }

    private val yushmadTad = setOf("त्वम्", "त्वाम्", "त्वा", "त्वया", "तुभ्यम्", "तव", "ते", "त्वयि", "त्वत्", "तत्", "तद्", "तम्", "तेन", "तस्मै", "तस्मात्", "तस्य", "तस्मिन्", "तौ", "ताभ्याम्", "तयोः", "तान्", "तैः", "तेभ्यः", "तेषाम्", "तेषु", "ताम्", "तया", "तस्यै", "तस्याः", "तस्याम्", "ताः", "ताभिः", "ताभ्यः", "तासाम्", "तासु", "ततक्षुः")
}
