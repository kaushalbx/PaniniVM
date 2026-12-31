package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.23 बिल्वतिष्ययोः स्वरितो वा: the last vowel of बिल्व and तिष्य is svarita or udātta. */
object BilvaTishyayohSvaritoSutra : PhitSutra(
    number = "1.23",
    text = "बिल्वतिष्ययोः स्वरितो वा",
    hindiExplanation = "बिल्व और तिष्य का अन्त विकल्प से स्वरित, अन्यथा उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("बिल्व", "तिष्य")) listOf(word.svaritaAt(word.last), word.at(word.last)) else emptyList()
}
