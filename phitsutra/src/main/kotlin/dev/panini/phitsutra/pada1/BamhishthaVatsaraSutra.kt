package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.7 बंहिष्ठवत्सरतिशत्थान्तानाम्: बंहिष्ठ, and words in वत्सर, ति, शत् and थ: संवत्सर, परिवत्सर, सप्तति, अशीति, चत्वारिंशत्, प्रभृथ. ति and शत् are those of the numerals, the examples of the Siddhāntakaumudī; शिति has its accent by 2.10. */
object BamhishthaVatsaraSutra : PhitSutra(
    number = "1.7",
    text = "बंहिष्ठवत्सरतिशत्थान्तानाम्",
    hindiExplanation = "बंहिष्ठ, वत्सर, ति, शत् और थ अन्त वाले शब्द अन्तोदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text == "बंहिष्ठ" || word.text.endsWith("वत्सर") || word.text.endsWith("थ") || PhitArtha.SANKHYA in word.arthas && (word.text.endsWith("ति") || word.text.endsWith("शत्"))) listOf(word.at(word.last)) else emptyList()
}
