package dev.panini.phitsutra.pada2

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 2.13 अर्धस्यासमद्योतने: अर्ध, a part, but not the equal half: अर्धो ग्रामस्य, अर्धं पिप्पल्याः. So the neuter of the equal half is not accented by 2.3 either. */
object ArdhasyaAsamadyotaneSutra : PhitSutra(
    number = "2.13",
    text = "अर्धस्यासमद्योतने",
    hindiExplanation = "बराबर आधे से भिन्न अर्थ में अर्ध आद्युदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("अर्ध") && PhitArtha.SAMA !in word.arthas) listOf(word.at(0)) else emptyList()

    override fun bars(word: PhitWord): Set<String> = if (word.text in setOf("अर्ध") && PhitArtha.SAMA in word.arthas) setOf("2.3") else emptySet()
}
