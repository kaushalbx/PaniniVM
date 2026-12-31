package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.13 शुक्लगौरयोरादिः: शुक्ल and गौर on the first vowel. Some take it as constant; the Siddhāntakaumudī reads the "optionally" of 1.12 on, because सरो॑ गौ॒रो यथा॑ पिब has the last. */
object ShuklagaurayorAdihSutra : PhitSutra(
    number = "1.13",
    text = "शुक्लगौरयोरादिः",
    hindiExplanation = "शुक्ल और गौर का आदि विकल्प से उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("शुक्ल", "गौर")) listOf(word.at(0), word.at(word.last)) else emptyList()
}
