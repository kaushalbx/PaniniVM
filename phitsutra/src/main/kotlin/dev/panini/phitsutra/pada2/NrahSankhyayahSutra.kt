package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.shiksha.Vyanjana

/** Phiṭsūtra 2.5 न्रः सङ्ख्यायाः: a numeral that ends in न् or र्: पञ्चन्, चतुर्. */
object NrahSankhyayahSutra : PhitSutra(
    number = "2.5",
    text = "न्रः सङ्ख्यायाः",
    hindiExplanation = "न् और र् अन्त वाली संख्या आद्युदात्त होती है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.SANKHYA in word.arthas && word.sounds.last() in setOf(Vyanjana.NA, Vyanjana.RA)) listOf(word.at(0)) else emptyList()
}
