package dev.panini.phitsutra.pada3

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 3.18 उशीरदाशेरकपालपलालशैवालश्यामाकशारीरशरावहृदयहिरण्यारण्यापत्यदेवराणाम्: the words named, on the first vowel. */
object UshiradinamAdihSutra : PhitSutra(
    number = "3.18",
    text = "उशीरदाशेरकपालपलालशैवालश्यामाकशारीरशरावहृदयहिरण्यारण्यापत्यदेवराणाम्",
    hindiExplanation = "उशीर आदि आद्युदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("उशीर", "दाशेर", "कपाल", "पलाल", "शैवाल", "श्यामाक", "शारीर", "शराव", "हृदय", "हिरण्य", "अरण्य", "अपत्य", "देवर")) listOf(word.at(0)) else emptyList()
}
