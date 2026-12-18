package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.95 गवियुधिभ्यां स्थिरः: the स् of स्थिर after गवि and युधि becomes ष्: गविष्ठिरः, युधिष्ठिरः.
 */
internal object GaviyudhibhyamSthirahSutra : ShatvaSutra("8.3.95", "गवियुधिभ्यां स्थिरः",
    "गवि और युधि के बाद स्थिर के सकार को षकार होता है, जैसे गविष्ठिरः, युधिष्ठिरः।", 830095) {
    override fun site(state: DerivationState): SaSite? =
        state.padadiSa(named("गवि", "युधि"), startsWithAny("स्थिर"), compound = true, upasarga = false)
}
