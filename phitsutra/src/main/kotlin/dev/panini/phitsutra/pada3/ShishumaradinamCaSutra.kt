package dev.panini.phitsutra.pada3

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 3.15 शिशुमारोदुम्बरबलीवर्दोष्ट्रारपुरूरवसां च: the words named, on the vowel before the last or on the second. */
object ShishumaradinamCaSutra : PhitSutra(
    number = "3.15",
    text = "शिशुमारोदुम्बरबलीवर्दोष्ट्रारपुरूरवसां च",
    hindiExplanation = "शिशुमार आदि का उपान्त्य या दूसरा स्वर उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("शिशुमार", "उदुम्बर", "बलीवर्द", "उष्ट्रार", "पुरूरवस्")) listOf(word.at(word.last - 1), word.at(1)) else emptyList()
}
