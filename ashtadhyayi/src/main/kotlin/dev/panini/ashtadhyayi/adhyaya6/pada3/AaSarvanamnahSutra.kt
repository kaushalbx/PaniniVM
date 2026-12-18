package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.91: आ सर्वनाम्नः. */
object AaSarvanamnahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.91",
    text = "आ सर्वनाम्नः",
    hindiExplanation = "दृक्-दृश से पहले सर्वनाम के अन्त्य को आ आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630091,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 30,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        SamasaMorphologicalFeature.PRONOUN in context.purvaPada.morphologicalFeatures &&
        context.uttaraPada.upadesha in setOf("दृक्", "दृश")
    override fun apply(context: SamasaRuleContext) =
        substitution(context, (context.purvaPada.varnas.dropLast(1) + Svara.AA).toDevanagari(), "6.3.91")
}
