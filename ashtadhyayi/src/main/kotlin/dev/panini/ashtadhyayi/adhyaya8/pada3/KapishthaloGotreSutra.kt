package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.91 कपिष्ठलो गोत्रे: कपिष्ठल has ष् when it names a gotra (stated by the speaker).
 */
internal object KapishthaloGotreSutra : ShatvaSutra("8.3.91", "कपिष्ठलो गोत्रे",
    "गोत्र के अर्थ में कपिष्ठल शब्द में षकार होता है।", 830091) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.GOTRA !in state.context.environments) null else state.padadiSa(named("कपि"), startsWithAny("स्थल"), compound = true, upasarga = false)
}
