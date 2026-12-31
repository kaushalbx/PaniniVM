package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 2.14 पीतद्र्वर्थानाम्: words for the deodar: पीतद्रु, सरल. */
object PitadrvarthanamAdihSutra : PhitSutra(
    number = "2.14",
    text = "पीतद्र्वर्थानाम्",
    hindiExplanation = "पीतद्रु के अर्थ वाले शब्द आद्युदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.PITADRU in word.arthas) listOf(word.at(0)) else emptyList()

    override fun bars(word: PhitWord): Set<String> = if (PhitArtha.PITADRU in word.arthas) setOf("2.25") else emptySet()
}
