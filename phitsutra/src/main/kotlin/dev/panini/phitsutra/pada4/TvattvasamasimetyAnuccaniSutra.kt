package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.10 त्वत्त्वसमसिमेत्यनुच्चानि: त्वत्, त्व, सम and सिम have no accent. The Kāśikā quotes it with नेम too (1.2.30). */
object TvattvasamasimetyAnuccaniSutra : PhitSutra(
    number = "4.10",
    text = "त्वत्त्वसमसिमेत्यनुच्चानि",
    hindiExplanation = "त्वत्, त्व, सम और सिम अनुदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("त्वत्", "त्व", "सम", "सिम", "नेम")) listOf(PhitSvara()) else emptyList()
}
