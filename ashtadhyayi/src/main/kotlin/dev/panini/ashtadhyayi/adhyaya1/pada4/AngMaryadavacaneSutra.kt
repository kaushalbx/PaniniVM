package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.analysis.SemanticRelation
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.89 आङ् मर्यादावचने: आङ् of a limit, left out or taken in: आ पाटलिपुत्राद् वृष्टो देवः, आ कुमारेभ्यो यशः पाणिनेः. */
object AngMaryadavacaneSutra : KarmapravacaniyaSutra("1.4.89", "आङ् मर्यादावचने",
    "मर्यादा और अभिविधि में आङ् कर्मप्रवचनीय होता है।", holds = { it.word == "आङ्" && it.means(NipataSense.MARYADA, NipataSense.ABHIVIDHI) }) {
    override fun relations(use: NipataUse) = setOf(SemanticRelation.KARMAPRAVACANIYA_GOVERNANCE, SemanticRelation.EXCLUSION_LIMIT, SemanticRelation.AP_ANG_PARI_KARMAPRAVACANIYA_LINK)
}
