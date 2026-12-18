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

/** 6.3.69: वाचंयमपुरंदरौ च. */
object VacamyamaPurandarauCaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.69",
    text = "वाचंयमपुरंदरौ च",
    hindiExplanation = "वाचंयम और पुरन्दर निपातित रूप हैं।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630069,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 50,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        (context.purvaPada.upadesha to context.uttaraPada.upadesha) in setOf("वाच्" to "यम", "पुर्" to "दर")
    override fun apply(context: SamasaRuleContext) =
        SamasaRuleResult.Formed(if (context.purvaPada.upadesha == "वाच्")"वाचंयम" else "पुरन्दर", "6.3.69 supplies the prescribed irregular form.", wholeStemOverride = true)
}
