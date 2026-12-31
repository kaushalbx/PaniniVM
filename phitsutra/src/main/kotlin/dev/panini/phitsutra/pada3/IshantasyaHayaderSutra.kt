package dev.panini.phitsutra.pada3

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.shiksha.Vyanjana

/** Phiṭsūtra 3.17 ईषान्तस्य हयादेरादिर्वा: words in ईषा that begin with a consonant, on the first vowel or the second: हलीषा, लाङ्गलीषा. */
object IshantasyaHayaderSutra : PhitSutra(
    number = "3.17",
    text = "ईषान्तस्य हयादेरादिर्वा",
    hindiExplanation = "व्यञ्जन से आरम्भ और ईषा अन्त वाले शब्द का आदि या दूसरा स्वर उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.sounds.first() is Vyanjana && word.text.endsWith("ीषा") && word.count > 2) listOf(word.at(0), word.at(1)) else emptyList()
}
