package dev.panini.phitsutra.pada4

import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutra
import dev.panini.phitsutra.PhitSvara
import dev.panini.phitsutra.PhitWord

/** Phiṭsūtra 4.11 सिमस्याथर्वणेऽन्त उदात्तः: सिम in the Atharvaveda, and where the Ṛgveda is seen to have it so (सि॒मस्मै॑); the speaker states it. */
object SimasyaAtharvaneSutra : PhitSutra(
    number = "4.11",
    text = "सिमस्याथर्वणेऽन्त उदात्तः",
    hindiExplanation = "अथर्ववेद में सिम अन्तोदात्त होता है।",
) {
    override fun accents(word: PhitWord): List<PhitSvara> = if (word.text in setOf("सिम") && PhitArtha.ATHARVANA in word.arthas) listOf(word.at(word.last)) else emptyList()
}
