package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.99 एति संज्ञायामगात्: in a name (stated by the speaker), a स् followed by ए becomes ष् after इण् or कु, but not after ग: हरिषेणः, वारिषेणः; not विष्वक्सेनः. After a nakṣatra 8.3.100 makes it optional.
 */
internal object EtiSamjnayamAgatSutra : ShatvaSutra("8.3.99", "एति संज्ञायामगात्",
    "संज्ञा में, सकार के बाद एकार हो तो, इण् या कवर्ग के बाद (गकार को छोड़कर) सकार को षकार होता है, जैसे हरिषेणः, वारिषेणः।", 830099) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.SAMJNA !in state.context.environments) null else state.padadiSa({ inKuNimitta(it) && it.varnas.lastOrNull() != Vyanjana.GA && !NakshatradvaSutra.isNakshatra(it) }, startsWithAny("से"), compound = true, upasarga = false)
}
