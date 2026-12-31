package dev.panini.phitsutra.pada2

import dev.panini.core.Linga
import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.shiksha.Svara

/** Phiṭsūtra 2.20 स्त्रीविषयवर्णाक्षुपूर्वाणाम्: words that are always feminine (मल्लिका), feminines of colours (श्येनी, हरिणी) and words with something before अक्षु (तरक्षु). A colour that is not feminine has 2.10, which this would leave without use. मल्लिका shows that 3.4 is not for a word that is always feminine. */
object StrivishayaVarnakshupurvanamSutra : PhitSutra(
    number = "2.20",
    text = "स्त्रीविषयवर्णाक्षुपूर्वाणाम्",
    hindiExplanation = "नित्य स्त्रीलिङ्ग शब्द, वर्णवाची स्त्रीलिङ्ग और अक्षु से पहले कुछ वाले शब्द आद्युदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.isStriVishaya || PhitArtha.VARNA in word.arthas && Linga.STRI in word.lingas || word.text.endsWith("क्षु") && word.count > 2 && word.vowel(word.last - 1) == Svara.A) listOf(word.at(0)) else emptyList()

    override fun bars(word: PhitWord): Set<String> = if (word.isStriVishaya) setOf("3.4") else emptySet()
}
