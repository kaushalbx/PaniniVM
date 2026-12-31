package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.phitsutra.ik

/** Phiṭsūtra 2.26 इगन्तानां च द्व्यषाम्: words of two vowels that end in इ, उ, ऋ or ऌ, long or short: कृषि. */
object IgantanamDvyashamSutra : PhitSutra(
    number = "2.26",
    text = "इगन्तानां च द्व्यषाम्",
    hindiExplanation = "दो स्वर वाले इगन्त शब्द आद्युदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.count == 2 && word.sounds.last() in ik) listOf(word.at(0)) else emptyList()
}
