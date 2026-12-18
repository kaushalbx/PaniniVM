package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.76 स्फुरतिस्फुलत्योर्निर्निविभ्यः: after निर्, नि, वि the स् of स्फुर् and स्फुल् optionally becomes ष्: निष्फुरति, विष्फुरति / विस्फुरति, विष्फुलति.
 */
internal object SphuratisphulatyorNirniviobhyahSutra : ShatvaSutra("8.3.76", "स्फुरतिस्फुलत्योर्निर्निविभ्यः",
    "निर्, नि और वि के बाद स्फुर् और स्फुल् धातुओं के सकार को विकल्प से षकार होता है, जैसे निष्फुरति, विष्फुरति, विस्फुरति।", 830076, vibhasha = true) {
    override fun site(state: DerivationState): SaSite? = state.upasargaRootSa(setOf("स्फुरँ", "स्फुलँ"), setOf("निस्", "निर्", "नि", "वि"))
}
