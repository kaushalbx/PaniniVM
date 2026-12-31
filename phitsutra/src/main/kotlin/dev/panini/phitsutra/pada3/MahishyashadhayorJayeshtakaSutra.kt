package dev.panini.phitsutra.pada3

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 3.19 महिष्याषाढयोर्जायेष्टकाख्या चेत्: महिषी as a wife and आषाढा as a brick of the altar. */
object MahishyashadhayorJayeshtakaSutra : PhitSutra(
    number = "3.19",
    text = "महिष्याषाढयोर्जायेष्टकाख्या चेत्",
    hindiExplanation = "पत्नी अर्थ में महिषी और ईंट अर्थ में आषाढा आद्युदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text == "महिषी" && PhitArtha.JAYA in word.arthas || word.text == "आषाढा" && PhitArtha.ISHTAKA in word.arthas) listOf(word.at(0)) else emptyList()
}
