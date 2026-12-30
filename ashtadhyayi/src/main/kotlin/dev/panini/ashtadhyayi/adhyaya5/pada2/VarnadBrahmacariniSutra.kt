package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.134 वर्णाद् ब्रह्मचारिणि: वर्णिन्. */
object VarnadBrahmacariniSutra : TaddhitaAffixSutra(
    "5.2.134", "वर्णाद् ब्रह्मचारिणि",
    "वर्ण से सूत्र के अर्थ में इनि होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("इनिँ"), blocks = setOf("5.2.115", "5.2.95", "5.2.127", "5.2.100"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वर्ण") && state.says(DerivationalEnvironment.BRAHMACARIN)
}
