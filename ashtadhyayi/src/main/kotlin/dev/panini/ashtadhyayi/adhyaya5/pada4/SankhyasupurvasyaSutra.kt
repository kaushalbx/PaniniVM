package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.140 संख्यासुपूर्वस्य: the final of पाद is elided after a numeral or सु. द्विपात्, सुपात्. */
object SankhyasupurvasyaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.140",
    text = "संख्यासुपूर्वस्य",
    hindiExplanation = "संख्या और सु के बाद पाद के अन्त्य का लोप होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540140,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 40,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.uttaraPada.upadesha == "पाद" &&
        (Samjna.SANKHYA in context.purvaPada.samjnas || context.purvaPada.upadesha == "सु")

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, listOf(Vyanjana.PA, Svara.A, Vyanjana.DA))
}
