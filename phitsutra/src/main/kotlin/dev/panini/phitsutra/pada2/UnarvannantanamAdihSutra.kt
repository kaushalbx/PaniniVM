package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.shiksha.Svara

/** Phiṭsūtra 2.9 उनर्वन्नन्तानाम्: words in उन, ऋ and वन्: वरुण, स्वसृ, पीवन्. */
object UnarvannantanamAdihSutra : PhitSutra(
    number = "2.9",
    text = "उनर्वन्नन्तानाम्",
    hindiExplanation = "उन, ऋ और वन् अन्त वाले शब्द आद्युदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text.endsWith("ुन") || word.text.endsWith("ुण") || word.sounds.last() == Svara.R || word.text.endsWith("वन्")) listOf(word.at(0)) else emptyList()
}
