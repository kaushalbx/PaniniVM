package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.analysis.SemanticRelation
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.98 विभाषा कृञि: with कृ that is an option: यदत्र मामधि करिष्यति. */
object VibhashaKrnyiAdhiSutra : KarmapravacaniyaSutra("1.4.98", "विभाषा कृञि",
    "कृ के साथ अधि विकल्प से कर्मप्रवचनीय होता है।", vibhasha = true, isKrOnly = true, holds = { it.word == "अधि" && it.means(NipataSense.ISHVARA) }) {
    override fun relations(use: NipataUse) = setOf(SemanticRelation.KARMAPRAVACANIYA_GOVERNANCE)
}
