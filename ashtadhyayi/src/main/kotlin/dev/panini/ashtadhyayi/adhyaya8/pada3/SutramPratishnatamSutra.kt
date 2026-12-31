package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.90 सूत्रं प्रतिष्णातम्: प्रतिष्णात has ष् when it means a thread (stated by the speaker).
 */
internal object SutramPratishnatamSutra : ShatvaSutra("8.3.90", "सूत्रं प्रतिष्णातम्",
    "सूत्र (धागे) के अर्थ में प्रतिष्णात शब्द में षकार होता है।", 830090) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.SUTRA_ARTHA !in state.context.environments) null else state.padadiSa(named("प्रति"), startsWithAny("स्ना"), compound = true, upasarga = true)
            ?.takeIf { site -> state.terms.dropWhile { it.id != site.termId }.joinToString("") { it.surface }.startsWith("स्नात") }
}
