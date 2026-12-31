package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.17 अर्यस्य स्वाम्याख्या चेत्: अर्य as "master", against 3.13. */
object AryasyaSvamyakhyaSutra : PhitSutra(
    number = "1.17",
    text = "अर्यस्य स्वाम्याख्या चेत्",
    hindiExplanation = "स्वामी का नाम हो तो अर्य अन्तोदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("अर्य") && PhitArtha.SVAMIN in word.arthas) listOf(word.at(word.last)) else emptyList()
}
