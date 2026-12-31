package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.shiksha.Vyanjana

/** Phiṭsūtra 1.5 ध्यपूर्वस्य स्त्रीविषयस्य: the last vowel after ध् or य् of a word that is always feminine: अन्तर्धा, छाया, माया, जाया. */
object DhyapurvasyaStrivishayasyaSutra : PhitSutra(
    number = "1.5",
    text = "ध्यपूर्वस्य स्त्रीविषयस्य",
    hindiExplanation = "नित्य स्त्रीलिङ्ग शब्द का अन्तिम स्वर, जिसके पहले ध् या य् हो, उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.isStriVishaya && word.before(word.last) in setOf(Vyanjana.DHA, Vyanjana.YA)) listOf(word.at(word.last)) else emptyList()
}
