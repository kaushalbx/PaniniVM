package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.3.75: नभ्राण्नपान्नवेदानासत्या नमुचिनकुलनखनपुंसकनक्षत्रनक्रनाकेषु प्रकृत्या. */
object NabhraanNapaanNavedaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.75",
    text = "नभ्राण्नपान्नवेदानासत्या नमुचिनकुलनखनपुंसकनक्षत्रनक्रनाकेषु प्रकृत्या",
    hindiExplanation = "सूत्र में पठित शब्दों में नञ् प्रकृतिभाव से रहता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630075,
    role = SutraRole.Niyama,
    action = SutraAction.NIYAMA,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.NAN_TATPURUSA,
    samasaPriority = 30,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        nanContext(context) &&
        context.uttaraPada.upadesha in prakrtiUttara
    override fun apply(context: SamasaRuleContext) =
        SamasaRuleResult.Formed(prefixed("न", context), "6.3.75 preserves नञ् in the listed lexical forms.", memberEdits = mapOf(0 to "न"))
}
