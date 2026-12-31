package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.shiksha.Svara

/** Phiṭsūtra 2.24 जनपदशब्दानामषान्तानाम्: names of countries that end in a vowel (अष् here is अच्, as in द्व्यष्): केकय, against 3.13. */
object JanapadashabdanamAshantanamSutra : PhitSutra(
    number = "2.24",
    text = "जनपदशब्दानामषान्तानाम्",
    hindiExplanation = "स्वरान्त जनपदनाम आद्युदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.JANAPADA in word.arthas && word.sounds.last() is Svara) listOf(word.at(0)) else emptyList()

    override fun bars(word: PhitWord): Set<String> = if (PhitArtha.JANAPADA in word.arthas && word.sounds.last() is Svara) setOf("3.13", "3.4") else emptySet()
}
