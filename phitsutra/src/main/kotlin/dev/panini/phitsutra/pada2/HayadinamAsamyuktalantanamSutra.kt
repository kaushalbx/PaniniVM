package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/** Phiṭsūtra 2.25 हयादीनामसंयुक्तलान्तानामन्तः पूर्वं वा: a word that begins with a consonant (हय्) and ends in ल with no other consonant: its last vowel or the one before, पलल, शलल, but एकल and मल्ल. */
object HayadinamAsamyuktalantanamSutra : PhitSutra(
    number = "2.25",
    text = "हयादीनामसंयुक्तलान्तानामन्तः पूर्वं वा",
    hindiExplanation = "व्यञ्जन से आरम्भ और अकेले ल अन्त वाले शब्द का अन्त या उससे पहला स्वर उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.count > 1 && word.sounds.first() is Vyanjana && word.text.endsWith("ल") && word.sounds[word.sounds.size - 3] is Svara) listOf(word.at(word.last), word.at(word.last - 1)) else emptyList()
}
