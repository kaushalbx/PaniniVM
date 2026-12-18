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

/** 7.1.102 उदोष्ठ्यपूर्वस्य: उर् when a labial of the aṅga precedes the ॠ: पूर्त. */
object UdOshthyapurvasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.102",
    text = "उदोष्ठ्यपूर्वस्य",
    hindiExplanation = "ओष्ठ्य वर्ण पूर्व हो तो ॠकारान्त धातु के ॠ को उ (उर्) होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710102,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rrFinalRoot()?.takeIf { it.varnas.getOrNull(it.varnas.lastIndex - 1) in oshthya }
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.U, Vyanjana.RA), sutra),
            "7.1.102 replaces the root's final ॠ with उर् after a labial.")
    }
}
