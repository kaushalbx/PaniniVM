package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.74 परेश्च: after परि too the स् of स्कन्द् optionally becomes ष्, in the niṣṭhā as well: परिष्कन्ता / परिस्कन्ता, परिष्कण्णः / परिस्कन्नः.
 */
internal object PareshcaSutra : ShatvaSutra("8.3.74", "परेश्च",
    "परि के बाद भी स्कन्द् धातु के सकार को विकल्प से षकार होता है, निष्ठा में भी, जैसे परिष्कन्ता, परिस्कन्ता, परिष्कण्णः।", 830074, vibhasha = true) {
    override fun site(state: DerivationState): SaSite? = state.upasargaRootSa(setOf("स्कन्दिँर्"), setOf("परि"))
}
