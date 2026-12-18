package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.core.SamasaType
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.3.81: अव्ययीभावे चाकाले. */
object AvyayibhaveCakaleSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.81",
    text = "अव्ययीभावे चाकाले",
    hindiExplanation = "कालवाची उत्तरपद को छोड़कर अव्ययीभाव में सह के स्थान पर स होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630081,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.AVYAYIBHAVA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        isSaha(context) &&
        context.samasaType == SamasaType.AVYAYIBHAVA &&
        SamasaSemanticRelation.TIME_REFERENCE !in context.semanticRelations
    override fun apply(context: SamasaRuleContext) = saStem(context, "6.3.81")
}
