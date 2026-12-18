package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.94 छन्दोनाम्नि च: विष्टार has ष् when it names a metre (stated by the speaker).
 */
internal object ChandonamniCaSutra : ShatvaSutra("8.3.94", "छन्दोनाम्नि च",
    "किसी छन्द के नाम में विष्टार शब्द में षकार होता है।", 830094) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.CHANDONAMA !in state.context.environments) null else state.padadiSa(named("वि"), startsWithAny("स्तार"), compound = true, upasarga = true)
}
