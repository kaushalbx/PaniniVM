package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.14 एवादीनामन्तः: एव, एवम्, नूनम् and सह. The Siddhāntakaumudī thinks doubtful the view of the ancients that सह has it on the first. */
object EvadinamAntahSutra : PhitSutra(
    number = "4.14",
    text = "एवादीनामन्तः",
    hindiExplanation = "एव आदि अन्तोदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("एव", "एवम्", "नूनम्", "सह")) listOf(word.at(word.last)) else emptyList()
}
