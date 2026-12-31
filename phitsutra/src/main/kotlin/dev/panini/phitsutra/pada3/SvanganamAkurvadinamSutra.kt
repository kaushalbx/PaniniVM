package dev.panini.phitsutra.pada3

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.phitsutra.kavarga
import dev.panini.shiksha.Vyanjana

/** Phiṭsūtra 3.3 स्वाङ्गानामकुर्वादीनाम्: names of limbs that do not begin with a guttural, र् or व्: ललाट, but कपोल, रसना, वदन. */
object SvanganamAkurvadinamSutra : PhitSutra(
    number = "3.3",
    text = "स्वाङ्गानामकुर्वादीनाम्",
    hindiExplanation = "तीन स्वर वाले अङ्गनाम का, कवर्ग, र् और व् आदि को छोड़कर, दूसरा स्वर उदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.count == 3 && PhitArtha.SVANGA in word.arthas && word.sounds.first() !in kavarga + setOf(Vyanjana.RA, Vyanjana.VA)) listOf(word.at(1)) else emptyList()
}
