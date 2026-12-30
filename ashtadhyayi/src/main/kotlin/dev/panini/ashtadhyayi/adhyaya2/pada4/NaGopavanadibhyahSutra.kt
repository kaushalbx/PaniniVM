package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.67 न गोपवनादिभ्यः: the eight that begin with गोपवन keep their अञ्: गौपवनाः, शैग्रवाः. The हरित group after them in the lists is, the Kāśikā says, there by mistake. */
object NaGopavanadibhyahSutra : TaddhitaNishedhaSutra(
    "2.4.67", "न गोपवनादिभ्यः",
    "गोपवन आदि आठ शब्दों से गोत्र-प्रत्यय का लुक् नहीं होता।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA, DerivationalMeaning.GOTRA), setOf("2.4.64"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.isIn("गोपवन", "शिग्रु", "बिन्दु", "भाजन", "अश्व", "अवतान", "श्यामाक", "श्वापर्ण") && state.says(DerivationalEnvironment.BAHUSHU)
}
