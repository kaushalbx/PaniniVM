package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.analysis.SemanticRelation
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.84 अनुर्लक्षणे: अनु when the noun marks and causes the thing: शाकल्यस्य संहितामनु प्रावर्षत्. */
object AnurLakshaneSutra : KarmapravacaniyaSutra("1.4.84", "अनुर्लक्षणे",
    "लक्षण (हेतु) अर्थ में अनु कर्मप्रवचनीय होता है।", holds = { it.word == "अनु" && it.means(NipataSense.LAKSHANA) }) {
    override fun relations(use: NipataUse) = setOf(SemanticRelation.KARMAPRAVACANIYA_GOVERNANCE, SemanticRelation.ANU_KARMAPRAVACANIYA_LINK)
}
