package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 2.8 खय्युवर्णं कृत्रिमाख्या चेत्: उ right before one of the sounds खय्, in the name of a made thing: कन्दुक, which 2.19 would accent on its first vowel. */
object KhayyuvarnamKrtrimakhyaSutra : PhitSutra(
    number = "2.8",
    text = "खय्युवर्णं कृत्रिमाख्या चेत्",
    hindiExplanation = "बनायी हुई वस्तु के नाम में खय् से पहले का उ उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.KRTRIMA in word.arthas && word.uBeforeKhay != null) listOf(word.at(requireNotNull(word.uBeforeKhay))) else emptyList()

    override fun bars(word: PhitWord): Set<String> = if (PhitArtha.KRTRIMA in word.arthas && word.uBeforeKhay != null) setOf("2.19") else emptySet()
}
