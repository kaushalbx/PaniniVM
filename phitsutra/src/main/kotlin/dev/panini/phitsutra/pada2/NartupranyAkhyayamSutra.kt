package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 2.22 नर्तुप्राण्याख्यायाम्: not in the name of a season or a living being, whatever rule would give it: वसन्त, कृकलास. This is read of words of more than two vowels, those 2.19 speaks of; else काक (2.7) would have no accent of its own. */
object NartupranyAkhyayamSutra : PhitSutra(
    number = "2.22",
    text = "नर्तुप्राण्याख्यायाम्",
    hindiExplanation = "ऋतु और प्राणी के नाम में बहुत स्वरों वाले शब्द को ऊपर कहा स्वर नहीं होता।",
) {
    override fun bars(word: PhitWord): Set<String> = if (word.count > 2 && (PhitArtha.RTU in word.arthas || PhitArtha.PRANIN in word.arthas)) setOf("2.7", "2.19") else emptySet()
}
