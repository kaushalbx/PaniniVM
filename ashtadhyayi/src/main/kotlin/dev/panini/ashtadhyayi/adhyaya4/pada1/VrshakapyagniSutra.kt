package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.37 वृषाकप्यग्निकुसितकुसीदानामुदात्तः: वृषाकपायी, अग्नायी, कुसितायी, कुसीदायी, each the wife of the one named. */
object VrshakapyagniSutra : StriAffixSutra(
    "4.1.37", "वृषाकप्यग्निकुसितकुसीदानामुदात्तः",
    "वृषाकपि, अग्नि, कुसित, कुसीद के अन्त्य को उदात्त ऐ और ङीप् होता है।",
    "ङीप्", blocks = setOf("4.1.4", "4.1.48"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.isIn("वृषाकपि", "अग्नि", "कुसित", "कुसीद") && state.says(DerivationalEnvironment.PUMYOGA)

    override fun shape(state: DerivationState, stem: DerivationTerm) = state.finalBecomes(stem, Svara.AI)
}
