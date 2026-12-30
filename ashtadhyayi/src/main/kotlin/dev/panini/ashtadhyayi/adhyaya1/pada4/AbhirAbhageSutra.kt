package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.analysis.SemanticRelation
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.91 अभिरभागे: अभि in those senses but a share: वृक्षमभि विद्योतते; but यदत्र ममाभिष्यात्. */
object AbhirAbhageSutra : KarmapravacaniyaSutra("1.4.91", "अभिरभागे",
    "भाग को छोड़कर उन्हीं अर्थों में अभि कर्मप्रवचनीय होता है।", holds = { it.word == "अभि" && it.means(NipataSense.LAKSHANA, NipataSense.ITTHAMBHUTAKHYANA, NipataSense.VIPSA) }) {
    override fun relations(use: NipataUse) = setOf(SemanticRelation.KARMAPRAVACANIYA_GOVERNANCE)
}
