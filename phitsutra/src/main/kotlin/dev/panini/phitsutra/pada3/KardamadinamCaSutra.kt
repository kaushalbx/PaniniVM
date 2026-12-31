package dev.panini.phitsutra.pada3

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 3.10 कर्दमादीनां च: कर्दम and others, on the first vowel or the second. The text names only कर्दम; the Kāśikā adds गान्धारि (6.2.12). */
object KardamadinamCaSutra : PhitSutra(
    number = "3.10",
    text = "कर्दमादीनां च",
    hindiExplanation = "कर्दम आदि का आदि या दूसरा स्वर उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("कर्दम", "गान्धारि")) listOf(word.at(0), word.at(1)) else emptyList()
}
