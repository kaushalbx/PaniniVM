package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.20 न कुपूर्वस्य कृत्तिकाख्या चेत्: not कृत्तिका, which then has its accent by 2.20. */
object NaKupurvasyaKrttikaSutra : PhitSutra(
    number = "1.20",
    text = "न कुपूर्वस्य कृत्तिकाख्या चेत्",
    hindiExplanation = "कृत्तिका नक्षत्र का अन्त उदात्त नहीं होता।",
) {
    override fun bars(word: PhitWord): Set<String> = if (word.text in setOf("कृत्तिका")) setOf("1.19") else emptySet()
}
