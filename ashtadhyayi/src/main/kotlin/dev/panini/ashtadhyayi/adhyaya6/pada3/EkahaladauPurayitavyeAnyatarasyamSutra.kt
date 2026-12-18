package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.59: एकहलादौ पूरयितव्येऽन्यतरस्याम्. */
object EkahaladauPurayitavyeAnyatarasyamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.59",
    text = "एकहलादौ पूरयितव्येऽन्यतरस्याम्",
    hindiExplanation = "जल से भरे जाने योग्य एक-हलादि उत्तरपद पर उदक के स्थान पर विकल्प से उद् होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 3,
    optional = true,
    kramaValue = 630059,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 20,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        hasFirst(context, "उदक") &&
        SamasaSemanticRelation.WATER_FILLED in context.semanticRelations &&
        context.uttaraPada.varnas.firstOrNull() is Vyanjana &&
        context.uttaraPada.varnas.getOrNull(1) is Svara
    override fun apply(context: SamasaRuleContext) = replaceFirst(context, "उद्", "6.3.59")
}
