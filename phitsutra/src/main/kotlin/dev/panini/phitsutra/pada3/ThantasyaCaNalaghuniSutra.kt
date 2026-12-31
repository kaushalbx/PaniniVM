package dev.panini.phitsutra.pada3

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 3.14 थान्तस्य च नालघुनी: in words in थ, ना or the light vowel, by turns, since a word has one udātta (6.1.158): सनाथ. It is taught for ना, so 1.7 gives way to it. */
object ThantasyaCaNalaghuniSutra : PhitSutra(
    number = "3.14",
    text = "थान्तस्य च नालघुनी",
    hindiExplanation = "थ अन्त वाले शब्द का ना या लघु स्वर उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.naBeforeTha != null) listOf(word.at(requireNotNull(word.naBeforeTha)), word.at(requireNotNull(word.naBeforeTha) - 1)) else emptyList()

    override fun bars(word: PhitWord): Set<String> = if (word.naBeforeTha != null) setOf("1.7") else emptySet()
}
