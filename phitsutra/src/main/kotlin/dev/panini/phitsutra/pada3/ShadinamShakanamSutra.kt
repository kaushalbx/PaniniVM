package dev.panini.phitsutra.pada3

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.shiksha.Vyanjana

/** Phiṭsūtra 3.5 शादीनां शाकानाम्: names of vegetables that begin with श्: शीतन्या, शतपुष्पा. The second example has four vowels, so the heading 3.2 is not held to here. */
object ShadinamShakanamSutra : PhitSutra(
    number = "3.5",
    text = "शादीनां शाकानाम्",
    hindiExplanation = "श् आदि वाले शाकनाम का दूसरा स्वर उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.count >= 3 && PhitArtha.SHAKA in word.arthas && word.sounds.first() == Vyanjana.SHA) listOf(word.at(1)) else emptyList()
}
