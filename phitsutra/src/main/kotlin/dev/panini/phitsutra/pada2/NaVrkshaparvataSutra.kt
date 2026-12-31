package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 2.17 न वृक्षपर्वतविशेषव्याघ्रसिंहमहिषाणाम्: not the names of trees and mountains, nor व्याघ्र, सिंह and महिष: ताल, मेरु. */
object NaVrkshaparvataSutra : PhitSutra(
    number = "2.17",
    text = "न वृक्षपर्वतविशेषव्याघ्रसिंहमहिषाणाम्",
    hindiExplanation = "वृक्ष और पर्वत विशेष के नाम, व्याघ्र, सिंह और महिष में यह नहीं होता।",
) {
    override fun bars(word: PhitWord): Set<String> = if (word.text in setOf("व्याघ्र", "सिंह", "महिष") || PhitArtha.VRKSHA in word.arthas || PhitArtha.PARVATA in word.arthas) setOf("2.16", "2.25") else emptySet()
}
