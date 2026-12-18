package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.71: श्येनतिलस्य पाते ञे (compound-member portion). */
object SyenaTilasyaPateNyeSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.71",
    text = "श्येनतिलस्य पाते ञे",
    hindiExplanation = "ञ्-प्रत्यययुक्त पात उत्तरपद पर श्येन और तिल को मुम् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630071,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 40,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("श्येन", "तिल") &&
        context.uttaraPada.upadesha == "पात" &&
        SamasaMorphologicalFeature.KHIT_DERIVED in context.uttaraPada.morphologicalFeatures
    override fun apply(context: SamasaRuleContext) = withMum(context, "6.3.71")
}
