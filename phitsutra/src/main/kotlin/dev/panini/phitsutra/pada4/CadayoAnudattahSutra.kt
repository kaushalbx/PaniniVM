package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.16 चादयोऽनुदात्ताः: च and others have no accent. The text names only च; वा, ह, स्म, चित् and इव are added as they stand without accent in the Veda. */
object CadayoAnudattahSutra : PhitSutra(
    number = "4.16",
    text = "चादयोऽनुदात्ताः",
    hindiExplanation = "च आदि अनुदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("च", "वा", "ह", "स्म", "चित्", "इव")) listOf(PhitSvara()) else emptyList()
}
