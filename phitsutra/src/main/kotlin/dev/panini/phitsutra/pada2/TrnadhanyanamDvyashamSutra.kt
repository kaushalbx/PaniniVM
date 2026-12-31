package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 2.4 तृणधान्यानां च द्व्यषाम्: names of grasses and grains with two vowels: कुश, काश, माष, तिल, but गोधूम. */
object TrnadhanyanamDvyashamSutra : PhitSutra(
    number = "2.4",
    text = "तृणधान्यानां च द्व्यषाम्",
    hindiExplanation = "दो स्वर वाले तृण और धान्य के नाम आद्युदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.count == 2 && (PhitArtha.TRNA in word.arthas || PhitArtha.DHANYA in word.arthas)) listOf(word.at(0)) else emptyList()
}
