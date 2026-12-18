package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.92 प्रष्ठोऽग्रगामिनि: प्रष्ठ has ष् when it means one who goes in front (stated by the speaker).
 */
internal object PrashthoAgragaminiSutra : ShatvaSutra("8.3.92", "प्रष्ठोऽग्रगामिनि",
    "आगे चलने वाले के अर्थ में प्रष्ठ शब्द में षकार होता है।", 830092) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.AGRAGAMI !in state.context.environments) null else state.padadiSa(named("प्र"), startsWithAny("स्थ"), compound = true, upasarga = true)
}
