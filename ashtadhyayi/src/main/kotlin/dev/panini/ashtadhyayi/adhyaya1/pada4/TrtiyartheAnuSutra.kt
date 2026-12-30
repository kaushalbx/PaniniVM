package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.analysis.SemanticRelation
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.85 तृतीयार्थे: अनु in the sense of the third case, along with: नदीमन्ववसिता सेना. */
object TrtiyartheAnuSutra : KarmapravacaniyaSutra("1.4.85", "तृतीयार्थे",
    "तृतीया के अर्थ (सह) में अनु कर्मप्रवचनीय होता है।", holds = { it.word == "अनु" && it.means(NipataSense.TRTIYARTHA) }) {
    override fun relations(use: NipataUse) = setOf(SemanticRelation.KARMAPRAVACANIYA_GOVERNANCE, SemanticRelation.ANU_KARMAPRAVACANIYA_LINK)
}
