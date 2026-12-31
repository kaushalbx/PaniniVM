package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.12 निपाता आद्युदात्ताः: particles: स्वाहा. */
object NipataAdyudattahSutra : PhitSutra(
    number = "4.12",
    text = "निपाता आद्युदात्ताः",
    hindiExplanation = "निपात आद्युदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.NIPATA in word.arthas) listOf(word.at(0)) else emptyList()
}
