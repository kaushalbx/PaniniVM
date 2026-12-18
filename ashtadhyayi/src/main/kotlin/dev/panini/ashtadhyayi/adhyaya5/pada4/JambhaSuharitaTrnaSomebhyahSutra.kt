package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.125 जम्भा सुहरिततृणसोमेभ्यः: जम्भन् is given ready-made with अनिच् after सु, हरित, तृण or सोम. सुजम्भा. */
object JambhaSuharitaTrnaSomebhyahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.125",
    text = "जम्भा सुहरिततृणसोमेभ्यः",
    hindiExplanation = "सु, हरित, तृण, सोम के बाद जम्भन् शब्द अनिच् समासान्त के साथ निपातित है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540125,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("सु", "हरित", "तृण", "सोम") &&
        context.uttaraPada.upadesha in setOf("जम्भ", "जम्भा")

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1) + listOf(Svara.A, Vyanjana.NA))
}
