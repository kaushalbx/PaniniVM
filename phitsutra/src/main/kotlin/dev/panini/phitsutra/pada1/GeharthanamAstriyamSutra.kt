package dev.panini.phitsutra.pada1

import dev.panini.core.Linga
import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 1.3 गेहार्थानामस्त्रियाम्: words for a house, not feminine: गेह, against 2.3; शाला is accented on its first vowel, which the exception implies. */
object GeharthanamAstriyamSutra : PhitSutra(
    number = "1.3",
    text = "गेहार्थानामस्त्रियाम्",
    hindiExplanation = "गृह के अर्थ वाले शब्द, स्त्रीलिङ्ग से भिन्न, अन्तोदात्त होते हैं।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (PhitArtha.GEHA in word.arthas) listOf(if (Linga.STRI in word.lingas) word.at(0) else word.at(word.last)) else emptyList()
}
