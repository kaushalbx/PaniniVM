package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.3.101: कोः कत्तत्पुरुषेऽचि. */
object KohKatTatpuruseAciSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.101",
    text = "कोः कत्तत्पुरुषेऽचि",
    hindiExplanation = "अजादि उत्तरपद वाले तत्पुरुष में कु के स्थान पर कत् होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630101,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 30,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.samasaType == SamasaType.TATPURUSA &&
        context.purvaPada.upadesha == "कु" &&
        context.uttaraPada.varnas.firstOrNull() is Svara
    override fun apply(context: SamasaRuleContext) = substitution(context, "कत्", "6.3.101")
}
