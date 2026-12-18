package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.shiksha.Svara
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

private fun vowelFinal(pada: SamasaPada) = pada.varnas.lastOrNull() is Svara

/** 6.3.67: अरुर्द्विषदजन्तस्य मुम्. */
object ArurDvisadAjantasyaMumSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.67",
    text = "अरुर्द्विषदजन्तस्य मुम्",
    hindiExplanation = "खित् उत्तरपद से पहले अरुस्, द्विषत् और अजन्त अनव्यय को मुम् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630067,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 20,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        SamasaMorphologicalFeature.KHIT_DERIVED in context.uttaraPada.morphologicalFeatures &&
        SamasaMorphologicalFeature.INDECLINABLE !in context.purvaPada.morphologicalFeatures &&
        (context.purvaPada.upadesha in setOf("अरुस्", "द्विषत्") || vowelFinal(context.purvaPada))
    override fun apply(context: SamasaRuleContext) = withMum(context, "6.3.67")
}
