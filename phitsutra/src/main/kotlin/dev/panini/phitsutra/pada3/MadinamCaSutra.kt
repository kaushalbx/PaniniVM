package dev.panini.phitsutra.pada3

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.shiksha.Vyanjana

/** Phiṭsūtra 3.4 मादीनां च: words that begin with म्: मलय, मकर. */
object MadinamCaSutra : PhitSutra(
    number = "3.4",
    text = "मादीनां च",
    hindiExplanation = "म् आदि वाले तीन स्वर के शब्दों का दूसरा स्वर उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.count == 3 && word.sounds.first() == Vyanjana.MA) listOf(word.at(1)) else emptyList()
}
