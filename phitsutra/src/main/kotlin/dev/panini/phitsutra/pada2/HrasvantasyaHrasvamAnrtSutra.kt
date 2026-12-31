package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.shiksha.Svara

/** Phiṭsūtra 2.11 ह्रस्वान्तस्य ह्रस्वमनृत्ताच्छील्ये: in a word of habit that ends in a short vowel, the first vowel if it is short and not ऋ: मुनि. */
object HrasvantasyaHrasvamAnrtSutra : PhitSutra(
    number = "2.11",
    text = "ह्रस्वान्तस्य ह्रस्वमनृत्ताच्छील्ये",
    hindiExplanation = "स्वभाव के अर्थ में ह्रस्वान्त शब्द का आदि ह्रस्व स्वर, ऋ को छोड़कर, उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.TACCHILYA in word.arthas && word.endsShort && word.vowel(0) in setOf(Svara.A, Svara.I, Svara.U)) listOf(word.at(0)) else emptyList()
}
