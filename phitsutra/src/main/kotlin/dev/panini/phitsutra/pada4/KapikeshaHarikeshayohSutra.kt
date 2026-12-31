package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.5 कपिकेशहरिकेशयोश्छन्दसि: each vowel of कपिकेश and हरिकेश by turns, in the Veda. */
object KapikeshaHarikeshayohSutra : PhitSutra(
    number = "4.5",
    text = "कपिकेशहरिकेशयोश्छन्दसि",
    hindiExplanation = "वेद में कपिकेश और हरिकेश का हर स्वर बारी-बारी से उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.chandas && word.text in setOf("कपिकेश", "हरिकेश")) word.vowels.indices.map { word.at(it) } else emptyList()
}
