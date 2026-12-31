package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 5.4.73 बहुव्रीहौ संख्येये डजबहुगणात्: a bahuvrīhi whose referent is numbered takes डच्, but not with बहु or गण;
 * the spelling alone is not enough. उपदशाः.
 *
 * Vārttika: `NistrimshadyarthamDacVartika`.
 */
object BahuvrihauSankhyeyeDajabahuganatSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.73",
    text = "बहुव्रीहौ संख्येये डजबहुगणात्",
    hindiExplanation = "संख्येय अर्थ वाले बहुव्रीहि में डच् (अ) समासान्त होता है, बहु और गण को छोड़कर।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540073,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 && SamasaSemanticRelation.NUMERICAL_REFERENT in context.semanticRelations &&
            context.purvaPada.upadesha !in setOf("बहु", "गण")

    override fun apply(context: SamasaRuleContext) = formedWithSuffix(context, listOf(Svara.A))
}
