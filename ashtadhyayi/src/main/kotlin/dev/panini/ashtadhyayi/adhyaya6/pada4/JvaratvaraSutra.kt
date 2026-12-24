package dev.panini.ashtadhyayi.adhyaya6.pada4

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

/** 6.4.20 ज्वरत्वरस्रिव्यविमवामुपधायाश्च: ऊठ् replaces both the व् and the penultimate: स्रूत, जूर्ति, ऊति. */
object JvaratvaraSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.20",
    text = "ज्वरत्वरस्रिव्यविमवामुपधायाश्च",
    hindiExplanation = "ज्वर्, त्वर्, स्रिव्, अव्, मव् के व् और उपधा दोनों को ऊठ् होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640020,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rootBeforeAnunasikaKviJhal()?.takeIf { it.isJvaradi() && Vyanjana.VA in it.varnas }
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        val va = root.varnas.indexOf(Vyanjana.VA)
        // In ज्वर् and त्वर् the penultimate follows the व्; in स्रिव्, अव् and मव् it precedes (Kāśikā).
        val start = if (va == root.varnas.lastIndex) va - 1 else va
        return DerivationChange(context.replaceTermVarnaRange(root.id, start, 2, listOf(Svara.UU), emptyMap(), sutra),
            "6.4.20 replaces the व् and the penultimate with ऊठ्.")
    }
}
