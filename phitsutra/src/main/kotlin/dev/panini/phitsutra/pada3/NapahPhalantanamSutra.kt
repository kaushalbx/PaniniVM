package dev.panini.phitsutra.pada3

import dev.panini.core.Linga
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 3.12 नपः फलान्तानाम्: neuters in फल, on the first vowel or the second: राजादनफल. */
object NapahPhalantanamSutra : PhitSutra(
    number = "3.12",
    text = "नपः फलान्तानाम्",
    hindiExplanation = "फल अन्त वाले नपुंसक का आदि या दूसरा स्वर उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (Linga.NAPUMSAKA in word.lingas && word.text.endsWith("फल") && word.count > 2) listOf(word.at(0), word.at(1)) else emptyList()
}
