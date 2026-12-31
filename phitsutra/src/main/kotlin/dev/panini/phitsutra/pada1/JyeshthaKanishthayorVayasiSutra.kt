package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.22 ज्येष्ठकनिष्ठयोर्वयसि: ज्येष्ठ and कनिष्ठ of age; as "best" and "least" they are accented on the first vowel by the न् of इष्ठन्. */
object JyeshthaKanishthayorVayasiSutra : PhitSutra(
    number = "1.22",
    text = "ज्येष्ठकनिष्ठयोर्वयसि",
    hindiExplanation = "आयु के अर्थ में ज्येष्ठ और कनिष्ठ अन्तोदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("ज्येष्ठ", "कनिष्ठ") && PhitArtha.VAYAS in word.arthas) listOf(word.at(word.last)) else emptyList()
}
