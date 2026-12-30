package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.35 स्थानान्तगोशालखरशालाच्च: गोस्थान, अश्वस्थान, गोशाल, खरशाल. */
object SthanantagoshalakharashalaccaSutra : TaddhitaLukSutra(
    "4.3.35", "स्थानान्तगोशालखरशालाच्च",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    setOf(DerivationalMeaning.JATA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.endsWith("स्थान") || stem.isIn("गोशाल", "खरशाल")
}
