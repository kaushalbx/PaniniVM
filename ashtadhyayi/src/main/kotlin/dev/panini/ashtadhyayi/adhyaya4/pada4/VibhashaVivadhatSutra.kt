package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.17 विभाषा विवधात्: विवधिक, वैवधिक, वीवधिक. */
object VibhashaVivadhatSutra : TaddhitaAffixSutra(
    "4.4.17", "विभाषा विवधात्",
    "विवध, वीवध से उससे ले जाने वाले के अर्थ में ष्ठन् और ठक् होता है।",
    setOf(DerivationalMeaning.HARATI), listOf("ष्ठन्", "ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("विवध", "वीवध")
}
