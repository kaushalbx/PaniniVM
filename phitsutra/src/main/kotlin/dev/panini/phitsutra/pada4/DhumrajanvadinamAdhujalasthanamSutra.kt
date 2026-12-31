package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.4 धूम्रजानुमुञ्जकेशकालवालस्थालीपाकानामधूजलस्थानाम्: each vowel of धूम्रजानु, मुञ्जकेश, कालवाल and स्थालीपाक by turns, but not those of धू, ज, ल and स्था. The text does not say which ल of कालवाल is meant, so neither is taken. */
object DhumrajanvadinamAdhujalasthanamSutra : PhitSutra(
    number = "4.4",
    text = "धूम्रजानुमुञ्जकेशकालवालस्थालीपाकानामधूजलस्थानाम्",
    hindiExplanation = "धूम्रजानु, मुञ्जकेश, कालवाल और स्थालीपाक के, धू, ज, ल और स्था को छोड़कर, सब स्वर बारी-बारी से उदात्त होते हैं।",
) {
    /** The vowels left out of each word: धू, ज, ल, स्था. */
    private val left = mapOf("धूम्रजानु" to setOf(0), "मुञ्जकेश" to setOf(1), "कालवाल" to setOf(1, 3), "स्थालीपाक" to setOf(0))

    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in left) word.vowels.indices.filter { it !in left.getValue(word.text) }.map { word.at(it) } else emptyList()
}
