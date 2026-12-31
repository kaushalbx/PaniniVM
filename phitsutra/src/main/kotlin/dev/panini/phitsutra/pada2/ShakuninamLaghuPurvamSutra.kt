package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 2.21 शकुनीनां च लघु पूर्वम्: in the name of a bird, the first light vowel: कुक्कुट, तित्तिरि. */
object ShakuninamLaghuPurvamSutra : PhitSutra(
    number = "2.21",
    text = "शकुनीनां च लघु पूर्वम्",
    hindiExplanation = "पक्षियों के नाम में पहला लघु स्वर उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.SHAKUNI in word.arthas && word.firstLaghu != null) listOf(word.at(requireNotNull(word.firstLaghu))) else emptyList()
}
