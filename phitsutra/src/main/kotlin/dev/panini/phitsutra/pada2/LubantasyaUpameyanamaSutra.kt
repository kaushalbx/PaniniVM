package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 2.16 लुबन्तस्योपमेयनामधेयस्य: the name of a person by what he is like, its affix dropped by लुप् (5.3.98): चञ्चा, "a man of straw". */
object LubantasyaUpameyanamaSutra : PhitSutra(
    number = "2.16",
    text = "लुबन्तस्योपमेयनामधेयस्य",
    hindiExplanation = "लुप् से बना, उपमेय का नाम बना शब्द आद्युदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.LUP_UPAMEYA in word.arthas) listOf(word.at(0)) else emptyList()
}
