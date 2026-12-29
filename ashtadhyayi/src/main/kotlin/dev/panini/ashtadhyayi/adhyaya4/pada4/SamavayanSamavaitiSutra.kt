package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.43 समवायान् समवैति: सामवायिक, सामाजिक. */
object SamavayanSamavaitiSutra : TaddhitaAffixSutra(
    "4.4.43", "समवायान् समवैति",
    "समवाय, समाज, समूह, सन्निवेश से उसमें सम्मिलित होने वाले के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.SAMAVAITI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("समवाय", "समाज", "समूह", "सन्निवेश")
}
