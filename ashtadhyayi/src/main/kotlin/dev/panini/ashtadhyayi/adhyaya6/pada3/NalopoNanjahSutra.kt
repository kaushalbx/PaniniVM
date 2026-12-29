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

/** 6.3.73: नलोपो नञः. */
object NalopoNanjahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.73",
    text = "नलोपो नञः",
    hindiExplanation = "उत्तरपद परे नञ् के नकार का लोप होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630073,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.NAN_TATPURUSA,
    samasaPriority = 10,
), SamasaSutra, dev.panini.sutra.UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        nanContext(context) &&
        context.uttaraPada.varnas.firstOrNull() !is Svara &&
        context.uttaraPada.upadesha !in prakrtiUttara
    override fun apply(context: SamasaRuleContext) =
        SamasaRuleResult.Formed(prefixed("अ", context), "6.3.73 deletes न् of नञ्.", memberEdits = mapOf(0 to "अ"))
}
