package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 2.15 ग्रामादीनां च: ग्राम and others. The text names ग्राम, सोम and याम. */
object GramadinamCaSutra : PhitSutra(
    number = "2.15",
    text = "ग्रामादीनां च",
    hindiExplanation = "ग्राम आदि आद्युदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("ग्राम", "सोम", "याम")) listOf(word.at(0)) else emptyList()
}
