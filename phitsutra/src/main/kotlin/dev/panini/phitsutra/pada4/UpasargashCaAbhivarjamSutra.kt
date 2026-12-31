package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.13 उपसर्गाश्चाभिवर्जम्: the upasargas but अभि, which is accented on its last vowel by 1.1. */
object UpasargashCaAbhivarjamSutra : PhitSutra(
    number = "4.13",
    text = "उपसर्गाश्चाभिवर्जम्",
    hindiExplanation = "अभि को छोड़कर उपसर्ग आद्युदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.UPASARGA in word.arthas && word.text != "अभि") listOf(word.at(0)) else emptyList()

    override fun bars(word: PhitWord): Set<String> = if (word.text == "अभि") setOf("4.12", "2.26") else emptySet()
}
