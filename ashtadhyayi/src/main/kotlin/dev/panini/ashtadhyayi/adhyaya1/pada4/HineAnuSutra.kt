package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.analysis.SemanticRelation
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.86 हीने: अनु of the lesser: अनु शाकटायनं वैयाकरणाः. */
object HineAnuSutra : KarmapravacaniyaSutra("1.4.86", "हीने",
    "हीन अर्थ में अनु कर्मप्रवचनीय होता है।", holds = { it.word == "अनु" && it.means(NipataSense.HINA) }) {
    override fun relations(use: NipataUse) = setOf(SemanticRelation.KARMAPRAVACANIYA_GOVERNANCE, SemanticRelation.ANU_KARMAPRAVACANIYA_LINK)
}
