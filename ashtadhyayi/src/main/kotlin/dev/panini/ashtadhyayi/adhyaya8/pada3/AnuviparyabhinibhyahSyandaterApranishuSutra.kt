package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.72 अनुविपर्यभिनिभ्यः स्यन्दतेरप्राणिषु: after अनु, वि, परि, अभि, नि the स् of स्यन्द् optionally becomes ष् (वा from 8.3.71) when what oozes is not a living being, as the speaker states: अनुष्यन्दते / अनुस्यन्दते तैलम्.
 */
internal object AnuviparyabhinibhyahSyandaterApranishuSutra : ShatvaSutra("8.3.72", "अनुविपर्यभिनिभ्यः स्यन्दतेरप्राणिषु",
    "अनु, वि, परि, अभि और नि के बाद स्यन्द् धातु के सकार को विकल्प से षकार होता है, जब बहने वाला कोई प्राणी न हो, जैसे अनुष्यन्दते, अनुस्यन्दते तैलम्।", 830072, vibhasha = true) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.APRANI !in state.context.environments) null else state.upasargaRootSa(setOf("स्यन्दूँ"), setOf("अनु", "वि", "परि", "अभि", "नि"))
}
