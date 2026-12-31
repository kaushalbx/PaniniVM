package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.10 छन्दसि च: in the Veda दक्षिण in any sense, on its first vowel or its last. */
object ChandasiCaDakshinasyaSutra : PhitSutra(
    number = "1.10",
    text = "छन्दसि च",
    hindiExplanation = "वेद में दक्षिण का आदि या अन्त उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("दक्षिण") && word.chandas) listOf(word.at(0), word.at(word.last)) else emptyList()
}
