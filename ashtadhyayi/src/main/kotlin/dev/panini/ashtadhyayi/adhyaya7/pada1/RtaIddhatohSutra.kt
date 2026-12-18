package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 7.1.100 ॠत इद्धातोः: इ (with र् by 1.1.51) for a root's final ॠ: किरति, शीर्ण, तीर्त्वा. */
object RtaIddhatohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.100",
    text = "ॠत इद्धातोः",
    hindiExplanation = "ॠकारान्त धातु-अङ्ग के ॠ को इ (इर्) होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710100,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rrFinalRoot()?.takeIf { it.varnas.getOrNull(it.varnas.lastIndex - 1) !in oshthya }
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.I, Vyanjana.RA), sutra),
            "7.1.100 replaces the root's final ॠ with इर्.")
    }
}
