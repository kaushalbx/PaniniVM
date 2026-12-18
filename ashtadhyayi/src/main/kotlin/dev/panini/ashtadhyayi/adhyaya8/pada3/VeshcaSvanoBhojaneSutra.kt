package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.69 वेश्च स्वनो भोजने: when eating is meant (stated by the speaker), the स् of स्वन् after वि, and after अव (8.3.68), becomes ष्, across अट् too (8.3.63): विष्वणति, अवष्वणति.
 */
internal object VeshcaSvanoBhojaneSutra : ShatvaSutra("8.3.69", "वेश्च स्वनो भोजने",
    "भोजन के अर्थ में वि और अव उपसर्ग के बाद स्वन् धातु के सकार को षकार होता है, जैसे विष्वणति, अवष्वणति।", 830069) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.BHOJANA !in state.context.environments) null else state.upasargaRootSa(setOf("स्वनँ"), setOf("वि", "अव"), throughAt = true)
}
