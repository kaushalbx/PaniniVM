package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.analysis.SemanticRelation
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.88 अपपरी वर्जने: अप and परि of leaving out, with the fifth case (2.3.10): अप त्रिगर्तेभ्यो वृष्टो देवः, परि त्रिगर्तेभ्यः. */
object ApapariVarjaneSutra : KarmapravacaniyaSutra("1.4.88", "अपपरी वर्जने",
    "वर्जन अर्थ में अप और परि कर्मप्रवचनीय होते हैं।", holds = { it.word in setOf("अप", "परि") && it.means(NipataSense.VARJANA) }) {
    override fun relations(use: NipataUse) = setOf(SemanticRelation.KARMAPRAVACANIYA_GOVERNANCE, SemanticRelation.EXCLUSION_LIMIT, SemanticRelation.AP_ANG_PARI_KARMAPRAVACANIYA_LINK)
}
