package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.1 फिषोऽन्त उदात्तः: the last vowel of an underived stem is udātta, unless a rule below says otherwise: उच्चैस्. */
object PhishontaUdattahSutra : PhitSutra(
    number = "1.1",
    text = "फिषोऽन्त उदात्तः",
    hindiExplanation = "प्रातिपदिक का अन्तिम स्वर उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = listOf(word.at(word.last))
}
