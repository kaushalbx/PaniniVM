package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.phitsutra.kavarga

/** Phiṭsūtra 2.7 प्राणिनां कुपूर्वम्: the first vowel of the name of a living being, right before a guttural: काक, वृक, शुक. */
object PraninamKupurvamSutra : PhitSutra(
    number = "2.7",
    text = "प्राणिनां कुपूर्वम्",
    hindiExplanation = "प्राणिनाम का आदि स्वर, जिसके बाद कवर्ग हो, उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.PRANIN in word.arthas && word.after(0) in kavarga) listOf(word.at(0)) else emptyList()
}
