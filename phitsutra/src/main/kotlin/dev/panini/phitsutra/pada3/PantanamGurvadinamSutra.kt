package dev.panini.phitsutra.pada3

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 3.6 पान्तानां गुर्वादीनाम्: words in प whose first vowel is heavy: पादप, आतप, but अनूप and नीप. */
object PantanamGurvadinamSutra : PhitSutra(
    number = "3.6",
    text = "पान्तानां गुर्वादीनाम्",
    hindiExplanation = "प अन्त और गुरु आदि वाले तीन स्वर के शब्दों का दूसरा स्वर उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.count == 3 && word.text.endsWith("प") && word.isGuru(0)) listOf(word.at(1)) else emptyList()
}
