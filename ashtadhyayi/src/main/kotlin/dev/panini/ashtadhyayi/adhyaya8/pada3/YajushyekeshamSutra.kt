package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.104 यजुष्येकेषाम्: in the Yajus (stated by the speaker), by some teachers, the ṣatva of 8.3.103 is optional: अर्चिभिष्ट्वम् / अर्चिभिस्त्वम्.
 */
internal object YajushyekeshamSutra : ShatvaSutra("8.3.104", "यजुष्येकेषाम्",
    "यजुर्वेद में कुछ आचार्यों के मत से यह षत्व विकल्प से होता है, जैसे अर्चिभिष्ट्वम्, अर्चिभिस्त्वम्।", 830104, vibhasha = true) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.YAJUSH !in state.context.environments) null else (0 until state.terms.lastIndex).firstNotNullOfOrNull { i ->
            val left = state.terms[i]
            val right = state.nextSoundedTerm(i) ?: return@firstNotNullOfOrNull null
            SaSite(left.id, left.varnas.lastIndex).takeIf {
                left.varnas.lastOrNull() == Vyanjana.SA && inKuNimitta(left) && right.surface in yushmadTad
            }
        }

    private val yushmadTad = setOf("त्वम्", "त्वाम्", "त्वा", "त्वया", "तुभ्यम्", "तव", "ते", "त्वयि", "त्वत्", "तत्", "तद्", "तम्", "तेन", "तस्मै", "तस्मात्", "तस्य", "तस्मिन्", "तौ", "ताभ्याम्", "तयोः", "तान्", "तैः", "तेभ्यः", "तेषाम्", "तेषु", "ताम्", "तया", "तस्यै", "तस्याः", "तस्याम्", "ताः", "ताभिः", "ताभ्यः", "तासाम्", "तासु", "ततक्षुः")
}
