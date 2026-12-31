package dev.panini.phitsutra.pada1

import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/** Phiṭsūtra 1.6 खान्तस्याश्मादेः: a word whose last consonant is ख्, not one that begins with श् or म्: नख, उखा, सुख, दुःख, but शिखा and मुख. */
object KhantasyaAshmadehSutra : PhitSutra(
    number = "1.6",
    text = "खान्तस्याश्मादेः",
    hindiExplanation = "ख् अन्त वाला शब्द, जिसके आदि में श् या म् न हो, अन्तोदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.before(word.last) == Vyanjana.KHA && word.sounds.last() is Svara && word.sounds.first() !in setOf(Vyanjana.SHA, Vyanjana.MA)) listOf(word.at(word.last)) else emptyList()
}
