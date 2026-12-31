package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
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

/**
 * 6.3.61: इको ह्रस्वोऽङ्यो गालवस्य.
 *
 * Vārttika: `BhrukumsadinamAkaraVartika`.
 */
object IkoHrasvoAnyyoGalavasyaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.61",
    text = "इको ह्रस्वोऽङ्यो गालवस्य",
    hindiExplanation = "गालव के मत में ङी को छोड़कर दीर्घ इक् का समास में ह्रस्व होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 3,
    optional = true,
    kramaValue = 630061,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 5,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        SamasaSemanticRelation.GALAVA_OPINION in context.semanticRelations &&
        longIkFinal(context.purvaPada) &&
        SamasaMorphologicalFeature.FEMININE_NGI !in context.purvaPada.morphologicalFeatures
    override fun apply(context: SamasaRuleContext): SamasaRuleResult { val first =
        shortIk(context.purvaPada); return SamasaRuleResult.Formed(firstAndRest(context, first), "6.3.61 optionally shortens the final long ik vowel.", memberEdits = mapOf(0 to first)) }
}
