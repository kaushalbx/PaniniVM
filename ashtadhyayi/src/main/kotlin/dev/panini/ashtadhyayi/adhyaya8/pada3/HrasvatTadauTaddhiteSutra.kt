package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.matchesAffix
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.101 ह्रस्वात्तादौ तद्धिते: after a short इण् vowel, the स् of a pada becomes ष् before a taddhita that begins with त: सर्पिष्टरम्, यजुष्टमम्.
 */
internal object HrasvatTadauTaddhiteSutra : ShatvaSutra("8.3.101", "ह्रस्वात्तादौ तद्धिते",
    "ह्रस्व इण् के बाद तकार से आरम्भ होने वाला तद्धित प्रत्यय परे रहते सकार को षकार होता है, जैसे सर्पिष्टरम्, यजुष्टमम्।", 830101) {
    // Vārttika: तिङन्तस्य प्रतिषेधो वक्तव्यः: भिन्द्युस्तराम्, छिन्द्युस्तराम्.
    override fun site(state: DerivationState): SaSite? = if (state.says(dev.panini.derivation.DerivationalEnvironment.TINGANTA)) null else (0 until state.terms.lastIndex).firstNotNullOfOrNull { i ->
        val left = state.terms[i]
        val right = state.nextSoundedTerm(i) ?: return@firstNotNullOfOrNull null
        val last = left.varnas.lastIndex
        SaSite(left.id, last).takeIf {
            right.kind == TermKind.PRATYAYA && dev.panini.core.KrtAffix.entries.none(right::matchesAffix) && // विस्ति with the kṛt क्तिन्
                right.varnas.firstOrNull() == Vyanjana.TA &&
                left.varnas.getOrNull(last) == Vyanjana.SA && left.varnas.getOrNull(last - 1) in shortIk
        }
    }

    private val shortIk = setOf(Svara.I, Svara.U, Svara.R, Svara.L)
}
