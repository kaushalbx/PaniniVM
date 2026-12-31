package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.3 पारावतस्योपोत्तमवर्जम्: each vowel of पारावत by turns, but not the one before the last. */
object ParavatasyaUpottamavarjamSutra : PhitSutra(
    number = "4.3",
    text = "पारावतस्योपोत्तमवर्जम्",
    hindiExplanation = "पारावत के, उपान्त्य को छोड़कर, सब स्वर बारी-बारी से उदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("पारावत")) word.vowels.indices.filter { it != word.last - 1 }.map { word.at(it) } else emptyList()
}
