package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.8 तिल्यशिक्यमत्यकार्ष्मर्यधान्यकन्याराजन्यमनुष्याणामन्तः: the last vowel of the words named is svarita. */
object TilyaShikyadinamAntahSutra : PhitSutra(
    number = "4.8",
    text = "तिल्यशिक्यमत्यकार्ष्मर्यधान्यकन्याराजन्यमनुष्याणामन्तः",
    hindiExplanation = "तिल्य आदि का अन्त स्वरित होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("तिल्य", "शिक्य", "मत्य", "कार्ष्मर्य", "धान्य", "कन्या", "राजन्य", "मनुष्य")) listOf(word.svaritaAt(word.last)) else emptyList()
}
