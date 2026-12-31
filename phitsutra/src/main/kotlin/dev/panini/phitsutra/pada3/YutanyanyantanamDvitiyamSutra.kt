package dev.panini.phitsutra.pada3

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/** Phiṭsūtra 3.7 युतान्यण्यन्तानाम्: words in युत, अनि and अणि: अयुत, धमनि, विपणि. */
object YutanyanyantanamDvitiyamSutra : PhitSutra(
    number = "3.7",
    text = "युतान्यण्यन्तानाम्",
    hindiExplanation = "युत, अनि और अणि अन्त वाले तीन स्वर के शब्दों का दूसरा स्वर उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.count == 3 && (word.text.endsWith("युत") || word.sounds.takeLast(3).let { it == listOf(Svara.A, Vyanjana.NA, Svara.I) || it == listOf(Svara.A, Vyanjana.NNA, Svara.I) })) listOf(word.at(1)) else emptyList()
}
