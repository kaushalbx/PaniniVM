package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 2.18 राजविशेषस्य यमन्वा चेत्: the name of a particular king whose first vowel is a vṛddhi (यमन्वा): आङ्ग, but अङ्ग. */
object RajavisheshasyaYamanvaSutra : PhitSutra(
    number = "2.18",
    text = "राजविशेषस्य यमन्वा चेत्",
    hindiExplanation = "विशेष राजा का नाम, आदि स्वर वृद्धि हो तो, आद्युदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.RAJAN in word.arthas && word.beginsWithVrddhi) listOf(word.at(0)) else emptyList()
}
