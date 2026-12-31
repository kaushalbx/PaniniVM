package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.shiksha.Svara

/** Phiṭsūtra 1.19 नक्षत्राणामाब्विषयाणाम्: names of lunar mansions in आ: आश्लेषा, अनुराधा, ज्येष्ठा, श्रविष्ठा, धनिष्ठा. */
object NakshatranamAbvishayanamSutra : PhitSutra(
    number = "1.19",
    text = "नक्षत्राणामाब्विषयाणाम्",
    hindiExplanation = "आप् अन्त वाले नक्षत्रनाम अन्तोदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.NAKSHATRA in word.arthas && word.sounds.last() == Svara.AA) listOf(word.at(word.last)) else emptyList()
}
