package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.103: तृणे च जातौ. */
object TrneCaJatauSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.103",
    text = "तृणे च जातौ",
    hindiExplanation = "जातिवाची तृण से पहले कु के स्थान पर कत् होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630103,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 40,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha == "कु" &&
        context.uttaraPada.upadesha == "तृण" &&
        SamasaSemanticRelation.SPECIES in context.semanticRelations
    override fun apply(context: SamasaRuleContext) = substitution(context, "कत्", "6.3.103")
}
