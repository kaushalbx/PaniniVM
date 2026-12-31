package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.16 अर्जुनस्य तृणाख्या चेत्: अर्जुन as the name of a grass, against 2.9. */
object ArjunasyaTrnakhyaSutra : PhitSutra(
    number = "1.16",
    text = "अर्जुनस्य तृणाख्या चेत्",
    hindiExplanation = "तृण का नाम हो तो अर्जुन अन्तोदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("अर्जुन") && PhitArtha.TRNA in word.arthas) listOf(word.at(word.last)) else emptyList()
}
