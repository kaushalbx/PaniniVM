package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 2.10 वर्णानां तणतिनितान्तानाम्: names of colours in त, ण, ति, नि and त्: एत, हरिण, शिति, पृश्नि, हरित्. */
object VarnanamTanatinitantanamSutra : PhitSutra(
    number = "2.10",
    text = "वर्णानां तणतिनितान्तानाम्",
    hindiExplanation = "त, ण, ति, नि और त् अन्त वाले वर्णवाची शब्द आद्युदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.VARNA in word.arthas && listOf("त", "ण", "ति", "नि", "त्").any { word.text.endsWith(it) }) listOf(word.at(0)) else emptyList()
}
