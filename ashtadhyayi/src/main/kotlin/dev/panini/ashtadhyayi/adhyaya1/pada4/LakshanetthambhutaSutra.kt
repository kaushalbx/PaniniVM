package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.analysis.SemanticRelation
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.90 लक्षणेत्थंभूताख्यानभागवीप्सासु प्रतिपर्यनवः: प्रति, परि and अनु of a mark, of telling how one is, of a share and of one after another: वृक्षं प्रति विद्योतते, साधुर्देवदत्तो मातरं प्रति, यदत्र मां प्रति स्यात्, वृक्षं वृक्षं प्रति सिञ्चति. */
object LakshanetthambhutaSutra : KarmapravacaniyaSutra("1.4.90", "लक्षणेत्थंभूताख्यानभागवीप्सासु प्रतिपर्यनवः",
    "लक्षण, इत्थंभूताख्यान, भाग और वीप्सा में प्रति, परि, अनु कर्मप्रवचनीय होते हैं।", holds = { it.word in setOf("प्रति", "परि", "अनु") && it.means(NipataSense.LAKSHANA, NipataSense.ITTHAMBHUTAKHYANA, NipataSense.BHAGA, NipataSense.VIPSA) }) {
    override fun relations(use: NipataUse) = setOf(SemanticRelation.KARMAPRAVACANIYA_GOVERNANCE, when (use.word) { "परि" -> SemanticRelation.PARI_KARMAPRAVACANIYA_LINK; "अनु" -> SemanticRelation.ANU_KARMAPRAVACANIYA_LINK; else -> SemanticRelation.PRATI_KARMAPRAVACANIYA_LINK })
}
