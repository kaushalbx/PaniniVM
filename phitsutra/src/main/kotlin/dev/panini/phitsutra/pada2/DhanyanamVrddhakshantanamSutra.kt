package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 2.23 धान्यानां च वृद्धक्षान्तानाम्: names of grains whose first vowel is a vṛddhi, in क or ष: श्यामाक, राजमाष. */
object DhanyanamVrddhakshantanamSutra : PhitSutra(
    number = "2.23",
    text = "धान्यानां च वृद्धक्षान्तानाम्",
    hindiExplanation = "वृद्ध धान्यनाम, क या ष अन्त वाले, आद्युदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.DHANYA in word.arthas && word.beginsWithVrddhi && (word.text.endsWith("क") || word.text.endsWith("ष"))) listOf(word.at(0)) else emptyList()
}
