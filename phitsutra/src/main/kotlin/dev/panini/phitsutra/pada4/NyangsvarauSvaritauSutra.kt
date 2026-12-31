package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.6 न्यङ्स्वरौ स्वरितौ: न्यङ् (न्यञ्च्) and स्वर् are svarita. */
object NyangsvarauSvaritauSutra : PhitSutra(
    number = "4.6",
    text = "न्यङ्स्वरौ स्वरितौ",
    hindiExplanation = "न्यङ् और स्वर् स्वरित होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("न्यङ्", "न्यञ्च्", "स्वर्")) listOf(word.svaritaAt(0)) else emptyList()
}
