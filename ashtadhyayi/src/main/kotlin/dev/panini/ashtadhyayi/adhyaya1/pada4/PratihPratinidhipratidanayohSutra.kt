package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.analysis.SemanticRelation
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.92 प्रतिः प्रतिनिधिप्रतिदानयोः: प्रति of one who stands for another and of giving in return, with the fifth case (2.3.11): अभिमन्युरर्जुनतः प्रति, माषानस्मै तिलेभ्यः प्रति यच्छति. */
object PratihPratinidhipratidanayohSutra : KarmapravacaniyaSutra("1.4.92", "प्रतिः प्रतिनिधिप्रतिदानयोः",
    "प्रतिनिधि और प्रतिदान में प्रति कर्मप्रवचनीय होता है।", holds = { it.word == "प्रति" && it.means(NipataSense.PRATINIDHI, NipataSense.PRATIDANA) }) {
    override fun relations(use: NipataUse) = setOf(SemanticRelation.KARMAPRAVACANIYA_GOVERNANCE, SemanticRelation.REPRESENTATIVE_EXCHANGE, SemanticRelation.REPRESENTATIVE_EXCHANGE_REFERENCE, SemanticRelation.PRATI_KARMAPRAVACANIYA_LINK)
}
