package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.66 यद्वृत्तान्नित्यम्: यो भु॒ङ्क्ते, यस्मै ददा॑ति. In the sense of "as one likes" it is optional (vārttika): यत्र क्व चन यज॑न्ते (Kāśikā). */
object YadvrttanNityamSutra : VakyaSvaraSutra("8.1.66", "यद्वृत्तान्नित्यम्",
    "यद् के रूप से परे तिङन्त अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.words.take(it.step.at).withIndex().any { (i, w) -> it.yadvrtta(w) && it.goesWith(i) }
    override fun optionalHere(it: VakyaAsk) = it.says(VakyaSense.YATHAKAMYA)
}
