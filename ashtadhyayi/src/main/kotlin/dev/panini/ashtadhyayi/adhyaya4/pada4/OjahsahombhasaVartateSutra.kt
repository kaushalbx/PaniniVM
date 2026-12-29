package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.27 ओजःसहोऽम्भसा वर्तते: औजसिक, साहसिक, आम्भसिक. */
object OjahsahombhasaVartateSutra : TaddhitaAffixSutra(
    "4.4.27", "ओजःसहोऽम्भसा वर्तते",
    "ओजस्, सहस्, अम्भस् से उससे वर्तने वाले के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.VARTATE), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ओजस्", "सहस्", "अम्भस्")
}
