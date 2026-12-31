package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.21 घृतादीनां च: घृत and others, against 2.3. The list is open and names only घृत; the Kāśikā puts अष्टन् (6.1.172), श्वेत (4.1.39) and पार (6.2.42) in it. */
object GhrtadinamCaSutra : PhitSutra(
    number = "1.21",
    text = "घृतादीनां च",
    hindiExplanation = "घृत आदि अन्तोदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("घृत", "अष्टन्", "श्वेत", "पार")) listOf(word.at(word.last)) else emptyList()
}
