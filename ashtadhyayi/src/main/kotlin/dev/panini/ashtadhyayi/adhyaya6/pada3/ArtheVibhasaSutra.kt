package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.100: अर्थे विभाषा. */
object ArtheVibhasaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.100",
    text = "अर्थे विभाषा",
    hindiExplanation = "अर्थ उत्तरपद से पहले अन्य को विकल्प से दुक् आगम होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 3,
    optional = true,
    kramaValue = 630100,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 40,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha == "अन्य" &&
        context.uttaraPada.upadesha == "अर्थ"
    override fun apply(context: SamasaRuleContext) = substitution(context, "अन्यद्", "6.3.100")
}
