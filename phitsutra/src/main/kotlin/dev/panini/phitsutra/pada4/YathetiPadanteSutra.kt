package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.17 यथेति पादान्ते: यथा has no accent at the end of a verse line: तं ने॒मिमृ॒भवो॑ यथा, but यथा॑ नो॒ अदि॑तिः॒ कर॑त्. */
object YathetiPadanteSutra : PhitSutra(
    number = "4.17",
    text = "यथेति पादान्ते",
    hindiExplanation = "पाद के अन्त में यथा अनुदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("यथा") && PhitArtha.PADANTA in word.arthas) listOf(PhitSvara()) else emptyList()
}
