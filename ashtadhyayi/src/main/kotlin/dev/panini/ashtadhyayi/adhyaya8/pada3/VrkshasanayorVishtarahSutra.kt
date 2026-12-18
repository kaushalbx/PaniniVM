package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.93 वृक्षासनयोर्विष्टरः: विष्टर has ष् when it means a tree or a seat (stated by the speaker).
 */
internal object VrkshasanayorVishtarahSutra : ShatvaSutra("8.3.93", "वृक्षासनयोर्विष्टरः",
    "वृक्ष और आसन के अर्थ में विष्टर शब्द में षकार होता है।", 830093) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.VRKSHA_ASANA !in state.context.environments) null else state.padadiSa(named("वि"), startsWithAny("स्तर"), compound = true, upasarga = true)
}
