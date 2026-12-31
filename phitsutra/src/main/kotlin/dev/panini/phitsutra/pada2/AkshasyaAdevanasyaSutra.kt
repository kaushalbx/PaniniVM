package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 2.12 अक्षस्यादेवनस्य: अक्ष, an axle, but not the die: तस्य॒ नाक्षः॑, अ॒क्षैर्मा दी॑व्यः. */
object AkshasyaAdevanasyaSutra : PhitSutra(
    number = "2.12",
    text = "अक्षस्यादेवनस्य",
    hindiExplanation = "जुए के पासे से भिन्न अर्थ में अक्ष आद्युदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("अक्ष") && PhitArtha.DEVANA !in word.arthas) listOf(word.at(0)) else emptyList()
}
