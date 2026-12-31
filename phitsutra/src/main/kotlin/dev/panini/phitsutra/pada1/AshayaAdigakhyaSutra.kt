package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.18 आशाया अदिगाख्या चेत्: आशा, unless it means a direction; that this is said shows that the direction is accented on the first vowel. */
object AshayaAdigakhyaSutra : PhitSutra(
    number = "1.18",
    text = "आशाया अदिगाख्या चेत्",
    hindiExplanation = "दिशा का नाम न हो तो आशा अन्तोदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("आशा")) listOf(if (PhitArtha.DISH in word.arthas) word.at(0) else word.at(word.last)) else emptyList()
}
