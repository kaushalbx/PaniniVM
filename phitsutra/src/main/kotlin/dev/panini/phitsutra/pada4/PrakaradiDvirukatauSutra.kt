package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.18 प्रकारादिद्विरुक्तौ परस्यान्त उदात्तः: in a word said twice for "somewhat" and the like (8.1.12), the last vowel of the second: पटुपटु. */
object PrakaradiDvirukatauSutra : PhitSutra(
    number = "4.18",
    text = "प्रकारादिद्विरुक्तौ परस्यान्त उदात्तः",
    hindiExplanation = "प्रकार आदि अर्थ की द्विरुक्ति में दूसरे का अन्त उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.PRAKARA in word.arthas && word.half != null) listOf(word.at(word.last)) else emptyList()
}
