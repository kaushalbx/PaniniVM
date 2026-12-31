package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.2 गोष्ठजस्य ब्राह्मणनामधेयस्य: each vowel of गोष्ठज, the name of a brahmin, by turns; of cattle it is a compound, accented on its last. */
object GoshthajasyaBrahmanaSutra : PhitSutra(
    number = "4.2",
    text = "गोष्ठजस्य ब्राह्मणनामधेयस्य",
    hindiExplanation = "ब्राह्मण का नाम हो तो गोष्ठज का हर स्वर बारी-बारी से उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("गोष्ठज") && PhitArtha.NAMADHEYA in word.arthas) word.vowels.indices.map { word.at(it) } else emptyList()
}
