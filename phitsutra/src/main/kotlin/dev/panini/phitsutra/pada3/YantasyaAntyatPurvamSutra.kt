package dev.panini.phitsutra.pada3

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/** Phiṭsūtra 3.13 यान्तस्यान्त्यात्पूर्वम्: the vowel before the last in words in य: कुलाय, तलय, वलय, क्षत्रिय. */
object YantasyaAntyatPurvamSutra : PhitSutra(
    number = "3.13",
    text = "यान्तस्यान्त्यात्पूर्वम्",
    hindiExplanation = "य अन्त वाले शब्द का उपान्त्य स्वर उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.count > 1 && word.before(word.last) == Vyanjana.YA && word.sounds.last() is Svara) listOf(word.at(word.last - 1)) else emptyList()
}
