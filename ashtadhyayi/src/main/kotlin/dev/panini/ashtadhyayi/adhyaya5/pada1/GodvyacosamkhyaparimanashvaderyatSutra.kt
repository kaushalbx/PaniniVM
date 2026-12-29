package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.39 गोद्व्यचोऽसंख्यापरिमाणाश्वादेर्यत्: गव्य, धन्य, स्वर्ग्य, यशस्य, आयुष्य. */
object GodvyacosamkhyaparimanashvaderyatSutra : TaddhitaAffixSutra(
    "5.1.39", "गोद्व्यचोऽसंख्यापरिमाणाश्वादेर्यत्",
    "सूत्र में कहे शब्दों से उसके निमित्त के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.NIMITTA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("गो", "यशस्", "आयुस्", "धन", "स्वर्ग", "वन")
}
