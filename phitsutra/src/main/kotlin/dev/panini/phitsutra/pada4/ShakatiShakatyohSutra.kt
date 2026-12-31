package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.1 शकटिशकट्योरक्षरमक्षरं पर्यायेण: each vowel of शकटि and शकटी by turns. */
object ShakatiShakatyohSutra : PhitSutra(
    number = "4.1",
    text = "शकटिशकट्योरक्षरमक्षरं पर्यायेण",
    hindiExplanation = "शकटि और शकटी का हर स्वर बारी-बारी से उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("शकटि", "शकटी")) word.vowels.indices.map { word.at(it) } else emptyList()
}
