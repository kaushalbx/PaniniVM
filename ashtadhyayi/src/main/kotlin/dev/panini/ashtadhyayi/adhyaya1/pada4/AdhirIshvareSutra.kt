package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.analysis.SemanticRelation
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.97 अधिरीश्वरे: अधि of a lord and what is his, with the seventh case (2.3.9): अधि ब्रह्मदत्ते पञ्चालाः, अधि पञ्चालेषु ब्रह्मदत्तः. */
object AdhirIshvareSutra : KarmapravacaniyaSutra("1.4.97", "अधिरीश्वरे",
    "स्वस्वामिसम्बन्ध में अधि कर्मप्रवचनीय होता है।", holds = { it.word == "अधि" && it.means(NipataSense.ISHVARA) && !it.withKr }) {
    override fun relations(use: NipataUse) = setOf(SemanticRelation.KARMAPRAVACANIYA_GOVERNANCE, SemanticRelation.SOVEREIGNTY_REFERENCE, SemanticRelation.ADHI_SOVEREIGNTY_KARMAPRAVACANIYA_LINK)
}
