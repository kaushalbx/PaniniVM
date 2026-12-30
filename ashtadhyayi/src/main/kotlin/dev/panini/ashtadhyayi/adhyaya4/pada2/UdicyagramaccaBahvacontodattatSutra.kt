package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.109 उदीच्यग्रामाच्च बह्वचोऽन्तोदात्तात्: शैवपुर. */
object UdicyagramaccaBahvacontodattatSutra : TaddhitaAffixSutra(
    "4.2.109", "उदीच्यग्रामाच्च बह्वचोऽन्तोदात्तात्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अञ् होता है।",
    TaddhitaArtha.shaishika, listOf("अञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.svaraCount() > 2 && state.says(DerivationalEnvironment.UDICYA) && state.says(DerivationalEnvironment.ANTODATTA)
}
