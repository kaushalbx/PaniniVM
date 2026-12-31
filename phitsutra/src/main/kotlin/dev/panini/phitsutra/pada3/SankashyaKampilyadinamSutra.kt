package dev.panini.phitsutra.pada3

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 3.16 साङ्काश्यकाम्पिल्यनासिक्यदार्वाघाटानाम्: the words named, on the second vowel, or else on the last, as the Kāśikā also has it (6.2.32). */
object SankashyaKampilyadinamSutra : PhitSutra(
    number = "3.16",
    text = "साङ्काश्यकाम्पिल्यनासिक्यदार्वाघाटानाम्",
    hindiExplanation = "साङ्काश्य आदि का दूसरा स्वर विकल्प से उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("साङ्काश्य", "काम्पिल्य", "नासिक्य", "दार्वाघाट")) listOf(word.at(1), word.at(word.last)) else emptyList()
}
