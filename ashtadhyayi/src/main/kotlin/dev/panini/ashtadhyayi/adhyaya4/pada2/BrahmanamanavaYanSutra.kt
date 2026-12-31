package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 4.2.42 ब्राह्मणमाणववाडवाद्यन्: ब्राह्मण्य, माणव्य; पृष्ठ्य by its vārttika.
 *
 * Vārttika: `ParshvaNasVartika`.
 */
object BrahmanamanavaYanSutra : TaddhitaAffixSutra(
    "4.2.42", "ब्राह्मणमाणववाडवाद्यन्",
    "ब्राह्मण, माणव, वाडव से समूह अर्थ में यन् होता है।",
    setOf(DerivationalMeaning.SAMUHA), listOf("यन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ब्राह्मण", "माणव", "वाडव", "पृष्ठ")
}
