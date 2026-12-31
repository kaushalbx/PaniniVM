package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.7 न्यर्बुदव्यल्कशयोरादिः: the first vowel of न्यर्बुद and व्यल्कशा is svarita. */
object NyarbudaVyalkashayorAdihSutra : PhitSutra(
    number = "4.7",
    text = "न्यर्बुदव्यल्कशयोरादिः",
    hindiExplanation = "न्यर्बुद और व्यल्कशा का आदि स्वरित होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("न्यर्बुद", "व्यल्कश", "व्यल्कशा")) listOf(word.svaritaAt(0)) else emptyList()
}
