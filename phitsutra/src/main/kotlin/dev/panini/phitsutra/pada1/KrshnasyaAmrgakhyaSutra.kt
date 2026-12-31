package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.11 कृष्णस्यामृगाख्या चेत्: कृष्ण, unless it names the deer, which is accented by 2.10. */
object KrshnasyaAmrgakhyaSutra : PhitSutra(
    number = "1.11",
    text = "कृष्णस्यामृगाख्या चेत्",
    hindiExplanation = "कृष्ण शब्द, मृग का नाम न हो तो, अन्तोदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("कृष्ण") && PhitArtha.MRGA !in word.arthas) listOf(word.at(word.last)) else emptyList()
}
