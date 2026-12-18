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

/** 6.3.83: प्रकृत्याशिष्यगोवत्सहलेषु. */
object PrakrtyasisyaGoVatsaHalesuSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.83",
    text = "प्रकृत्याशिष्यगोवत्सहलेषु",
    hindiExplanation = "आशीर्वाद में गो, वत्स और हल को छोड़कर सह प्रकृतिभाव से रहता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630083,
    role = SutraRole.Niyama,
    action = SutraAction.NIYAMA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 100,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha == "सह" &&
        SamasaSemanticRelation.BENEDICTION in context.semanticRelations &&
        context.uttaraPada.upadesha !in setOf("गो", "वत्स", "हल")
    override fun apply(context: SamasaRuleContext) =
        SamasaRuleResult.Formed(context.padas.joinToString("") { it.upadesha }, "6.3.83 preserves सह in a benediction.")
}
