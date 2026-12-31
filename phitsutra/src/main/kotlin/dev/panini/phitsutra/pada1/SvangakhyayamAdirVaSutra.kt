package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.9 स्वाङ्गाख्यायामादिर्वा: दक्षिण as the name of a limb, the right arm, on its first vowel or its last. */
object SvangakhyayamAdirVaSutra : PhitSutra(
    number = "1.9",
    text = "स्वाङ्गाख्यायामादिर्वा",
    hindiExplanation = "अपने अङ्ग की आख्या में दक्षिण का आदि या अन्त उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("दक्षिण") && PhitArtha.SVANGA in word.arthas) listOf(word.at(0), word.at(word.last)) else emptyList()
}
