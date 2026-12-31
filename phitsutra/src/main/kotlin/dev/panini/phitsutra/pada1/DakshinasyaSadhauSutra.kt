package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.8 दक्षिणस्य साधौ: दक्षिण in the sense of "skilled"; the pronoun has its accent by 2.6, and in another sense by 2.19. */
object DakshinasyaSadhauSutra : PhitSutra(
    number = "1.8",
    text = "दक्षिणस्य साधौ",
    hindiExplanation = "साधु अर्थ में दक्षिण शब्द अन्तोदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("दक्षिण") && PhitArtha.SADHU in word.arthas) listOf(word.at(word.last)) else emptyList()
}
