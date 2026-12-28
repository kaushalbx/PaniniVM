package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.74 विभाषितं विशेषवचने बहुवचनम्: देवाः॒ शर॑ण्याः, देवाः॑ शरण्याः (Kāśikā). */
object VibhashitamVisheshavacaneSutra : VakyaSvaraSutra("8.1.74", "विभाषितं विशेषवचने बहुवचनम्",
    "बहुवचनान्त पूर्व आमन्त्रित विकल्प से अविद्यमानवत् होता है।", VakyaKarya.GANANA, optional = true) {
    override fun applies(it: VakyaAsk): Boolean = it.sameOne && it.words[it.judged!!].vacana == Vacana.BAHUVACANA
}
