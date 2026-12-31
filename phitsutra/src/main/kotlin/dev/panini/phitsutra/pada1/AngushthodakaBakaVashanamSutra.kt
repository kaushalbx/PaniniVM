package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.14 अङ्गुष्ठोदकबकवशानां छन्दस्यन्तः: अङ्गुष्ठ, उदक, बक and वशा in the Veda. वशा would have that accent without the rule, so its mention restricts it to the Veda, and elsewhere the first vowel has it. */
object AngushthodakaBakaVashanamSutra : PhitSutra(
    number = "1.14",
    text = "अङ्गुष्ठोदकबकवशानां छन्दस्यन्तः",
    hindiExplanation = "वेद में अङ्गुष्ठ, उदक, बक और वशा अन्तोदात्त होते हैं; लोक में वशा आद्युदात्त है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text == "वशा" || word.chandas && word.text in setOf("अङ्गुष्ठ", "उदक", "बक")) listOf(if (word.chandas) word.at(word.last) else word.at(0)) else emptyList()
}
