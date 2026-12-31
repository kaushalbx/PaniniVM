package dev.panini.phitsutra.pada1

import dev.panini.core.Linga
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.4 गुदस्य च: गुद, against 2.6; the feminine गुदा keeps the first. */
object GudasyaCaSutra : PhitSutra(
    number = "1.4",
    text = "गुदस्य च",
    hindiExplanation = "गुद शब्द, स्त्रीलिङ्ग से भिन्न, अन्तोदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("गुद") && Linga.STRI !in word.lingas) listOf(word.at(word.last)) else emptyList()
}
