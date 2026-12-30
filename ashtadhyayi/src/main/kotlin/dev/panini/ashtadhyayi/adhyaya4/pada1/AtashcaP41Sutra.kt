package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.177 अतश्च: शूरसेन, मद्र. */
object AtashcaP41Sutra : TaddhitaLukSutra(
    "4.1.177", "अतश्च",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = affix.upadesha in setOf("अञ्", "अण्") && state.hasSamjna(affix, dev.panini.shiksha.Samjna.TADRAJA) && state.says(DerivationalEnvironment.STRI_APATYA)
}
