package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 2.2 ह्रस्वान्तस्य स्त्रीविषयस्य: a word that is always feminine and ends in a short vowel: बलि, तनु. */
object HrasvantasyaStrivishayasyaSutra : PhitSutra(
    number = "2.2",
    text = "ह्रस्वान्तस्य स्त्रीविषयस्य",
    hindiExplanation = "ह्रस्वान्त नित्य स्त्रीलिङ्ग शब्द आद्युदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.isStriVishaya && word.endsShort) listOf(word.at(0)) else emptyList()
}
