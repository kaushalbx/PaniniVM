package dev.panini.phitsutra.pada3

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 3.8 मकरवरूढपारेवतवितस्तेक्ष्वार्जिद्राक्षाकलोमाकाष्ठापेष्ठाकाशीनामादिर्वा: the first vowel or the second of the words named. */
object MakaraVarudhadinamAdirVaSutra : PhitSutra(
    number = "3.8",
    text = "मकरवरूढपारेवतवितस्तेक्ष्वार्जिद्राक्षाकलोमाकाष्ठापेष्ठाकाशीनामादिर्वा",
    hindiExplanation = "मकर आदि का आदि या दूसरा स्वर उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("मकर", "वरूढ", "पारेवत", "वितस्ता", "इक्षु", "आर्जि", "द्राक्षा", "कला", "उमा", "काष्ठा", "पेष्ठा", "काशी")) listOf(word.at(0), word.at(1)) else emptyList()
}
