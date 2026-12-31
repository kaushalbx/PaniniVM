package dev.panini.phitsutra.pada3

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 3.11 सुगन्धितेजनस्य ते वा: सुगन्धितेजन on the first vowel, the second or that of ते, by turns. */
object SugandhitejanasyaTeVaSutra : PhitSutra(
    number = "3.11",
    text = "सुगन्धितेजनस्य ते वा",
    hindiExplanation = "सुगन्धितेजन का आदि, दूसरा या ते उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("सुगन्धितेजन")) listOf(word.at(0), word.at(1), word.at(3)) else emptyList()
}
