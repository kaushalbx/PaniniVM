package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 2.3 नब्विषयस्यानिसन्तस्य: a word that is always neuter, unless it ends in इस्: वन, but सर्पिस्. */
object NabvishayasyaAnisantasyaSutra : PhitSutra(
    number = "2.3",
    text = "नब्विषयस्यानिसन्तस्य",
    hindiExplanation = "नित्य नपुंसक शब्द, इस् अन्त वाले को छोड़कर, आद्युदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.isNapVishaya && !word.text.endsWith("िस्")) listOf(word.at(0)) else emptyList()
}
