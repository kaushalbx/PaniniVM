package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.15 पृष्ठस्य च: पृष्ठ on its last vowel in the Veda, and optionally elsewhere, where 2.6 gives the first. */
object PrshthasyaCaSutra : PhitSutra(
    number = "1.15",
    text = "पृष्ठस्य च",
    hindiExplanation = "पृष्ठ वेद में अन्तोदात्त होता है, भाषा में विकल्प से।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("पृष्ठ")) if (word.chandas) listOf(word.at(word.last)) else listOf(word.at(word.last), word.at(0)) else emptyList()
}
