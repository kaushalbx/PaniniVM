package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.TaddhitaAffixSutra
import dev.panini.ashtadhyayi.madeWith
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalMeaning

/** 5.4.15 अणिनुणः: अण् after a word in इनुण्, with no sense of its own: सांराविण. */
object AnInunahSutra : TaddhitaAffixSutra(
    "5.4.15", "अणिनुणः", "इनुण्-अन्त से स्वार्थ में अण् होता है।",
    senses = setOf(DerivationalMeaning.ABHIVIDHI_BHAVA),
    affixes = listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.madeWith("इनुण्")
}
