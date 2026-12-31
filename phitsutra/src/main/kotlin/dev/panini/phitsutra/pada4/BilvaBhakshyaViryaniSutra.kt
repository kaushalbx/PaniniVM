package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.9 बिल्वभक्ष्यवीर्याणि छन्दसि: the last vowel of बिल्व, भक्ष्य and वीर्य is svarita in the Veda. */
object BilvaBhakshyaViryaniSutra : PhitSutra(
    number = "4.9",
    text = "बिल्वभक्ष्यवीर्याणि छन्दसि",
    hindiExplanation = "वेद में बिल्व, भक्ष्य और वीर्य का अन्त स्वरित होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.chandas && word.text in setOf("बिल्व", "भक्ष्य", "वीर्य")) listOf(word.svaritaAt(word.last)) else emptyList()
}
