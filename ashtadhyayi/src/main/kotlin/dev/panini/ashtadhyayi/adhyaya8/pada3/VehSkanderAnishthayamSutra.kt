package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.73 वेः स्कन्देरनिष्ठायाम्: except in the niṣṭhā, the स् of स्कन्द् after वि optionally becomes ष्: विष्कन्ता / विस्कन्ता, but only विस्कन्नः.
 */
internal object VehSkanderAnishthayamSutra : ShatvaSutra("8.3.73", "वेः स्कन्देरनिष्ठायाम्",
    "निष्ठा को छोड़कर, वि के बाद स्कन्द् धातु के सकार को विकल्प से षकार होता है, जैसे विष्कन्ता, विस्कन्ता; निष्ठा में विस्कन्नः।", 830073, vibhasha = true) {
    override fun site(state: DerivationState): SaSite? = state.upasargaRootSa(setOf("स्कन्दिँर्"), setOf("वि"))
        ?.takeIf { (id, index) -> state.terms.first { it.id == id }.textFrom(index).let { !it.startsWith("स्कन्न") && !it.startsWith("स्कण्ण") } }
}
