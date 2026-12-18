package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 6.1.74: आङ्माङोश्च. After आङ् or माङ् the तुक् before छ is obligatory (आच्छादयति, मा च्छिदत्), not 6.1.76's option. */
object AngMangoshcaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.74",
    text = "आङ्माङोश्च",
    hindiExplanation = "आङ् और माङ् के बाद छकार परे होने पर नित्य तुक् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610074,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState) = state.cheTukSites().firstOrNull { state.isAngMang(it) }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = DerivationChange(
        context.insertTuk(requireNotNull(site(context)), sutra), "6.1.74 inserts तुक् after आङ्/माङ् before छ्.")
}
