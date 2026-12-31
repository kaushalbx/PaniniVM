package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.TaddhitaAffixSutra
import dev.panini.ashtadhyayi.madeWith
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalMeaning

/** 5.4.14 णचः स्त्रियामञ्: अञ् after a word in णच्, with no sense of its own: व्यावक्रोशी (ङीप् by 4.1.15). */
object NacahStriyamAnSutra : TaddhitaAffixSutra(
    "5.4.14", "णचः स्त्रियामञ्", "स्त्रीलिङ्ग में णच्-अन्त से स्वार्थ में अञ् होता है।",
    senses = setOf(DerivationalMeaning.KARMA_VYATIHARA),
    affixes = listOf("अञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.madeWith("णच्")
}
