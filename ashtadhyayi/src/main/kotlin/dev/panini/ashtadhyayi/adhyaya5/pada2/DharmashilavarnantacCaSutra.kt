package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.132 धर्मशीलवर्णान्ताच्च: ब्राह्मणधर्मिन्, ब्राह्मणशीलिन्, ब्राह्मणवर्णिन्. */
object DharmashilavarnantacCaSutra : TaddhitaAffixSutra(
    "5.2.132", "धर्मशीलवर्णान्ताच्च",
    "धर्म, शील और वर्ण अन्त वाले से मत्वर्थ में इनि ही होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("इनिँ"), blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = listOf("धर्म", "शील", "वर्ण").any(stem::endsWith)
}
