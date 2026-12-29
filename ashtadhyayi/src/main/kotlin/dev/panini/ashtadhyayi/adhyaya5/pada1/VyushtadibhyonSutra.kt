package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.97 व्युष्टादिभ्योऽण्: वैयुष्ट, नैत्य. */
object VyushtadibhyonSutra : TaddhitaAffixSutra(
    "5.1.97", "व्युष्टादिभ्योऽण्",
    "व्युष्ट, नित्य, निष्क्रमण, प्रवेशन आदि से उस काल में दिये या किये जाने वाले के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.TATRA_DIYATE), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("व्युष्ट", "नित्य", "निष्क्रमण", "प्रवेशन", "तीर्थ", "सङ्ग्राम", "सङ्घात")
}
