package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.shiksha.Svara

/** Phiṭsūtra 2.6 स्वाङ्गशिटामदन्तानाम्: names of limbs and pronouns (शिट्) in अ: कर्ण, ओष्ठ, विश्व. */
object SvangashitamAdantanamSutra : PhitSutra(
    number = "2.6",
    text = "स्वाङ्गशिटामदन्तानाम्",
    hindiExplanation = "अकारान्त अङ्गनाम और सर्वनाम आद्युदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.sounds.last() == Svara.A && (PhitArtha.SVANGA in word.arthas || PhitArtha.SARVANAMAN in word.arthas)) listOf(word.at(0)) else emptyList()
}
