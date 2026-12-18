package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.89 निनदीभ्यां स्नातेः कौशले: when skill is meant (stated by the speaker), the स् of स्ना after नि and नदी becomes ष्: निष्णातः, नदीष्णः.
 */
internal object NinadibhyamSnatehKaushaleSutra : ShatvaSutra("8.3.89", "निनदीभ्यां स्नातेः कौशले",
    "कुशलता के अर्थ में नि और नदी के बाद स्ना धातु के सकार को षकार होता है, जैसे निष्णातः, नदीष्णः।", 830089) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.KAUSHALA !in state.context.environments) null else state.padadiSa(named("नि", "नदी"), startsWithAny("स्न"), compound = true, upasarga = true)
}
