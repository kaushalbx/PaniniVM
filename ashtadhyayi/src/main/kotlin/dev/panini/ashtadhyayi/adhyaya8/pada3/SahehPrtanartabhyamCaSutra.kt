package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.109 सहेः पृतनर्ताभ्यां च: in the Veda the स् of सह् after पृतना and ऋत becomes ष्: पृतनाषाहम्, ऋताषाहम्.
 */
internal object SahehPrtanartabhyamCaSutra : ShatvaSutra("8.3.109", "सहेः पृतनर्ताभ्यां च",
    "वेद में पृतना और ऋत के बाद सह् धातु के सकार को षकार होता है, जैसे पृतनाषाहम्, ऋताषाहम्।", 830109) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.CHANDAS !in state.context.environments) null else state.padadiSa(named("पृतना", "ऋत", "ऋता"), startsWithAny("सह", "साह", "साढ", "साड", "साट"), compound = true, upasarga = false)
}
