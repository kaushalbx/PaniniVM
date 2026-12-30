package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.166 लुप् च. */
object LupCaSutra : TaddhitaLukSutra(
    "4.3.166", "लुप् च",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् विकल्प से होता है।",
    setOf(DerivationalMeaning.PHALA), vibhasha = true, blocks = setOf("4.3.163"),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.isIn("जम्बू") && affix.createdBySutra == "4.3.134"
}
