package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.12 वा नामधेयस्य: कृष्ण as the name of a person, optionally; else the first vowel (2.10). */
object VaNamadheyasyaKrshnasyaSutra : PhitSutra(
    number = "1.12",
    text = "वा नामधेयस्य",
    hindiExplanation = "किसी का नाम हो तो कृष्ण विकल्प से अन्तोदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("कृष्ण") && PhitArtha.NAMADHEYA in word.arthas) listOf(word.at(word.last), word.at(0)) else emptyList()
}
