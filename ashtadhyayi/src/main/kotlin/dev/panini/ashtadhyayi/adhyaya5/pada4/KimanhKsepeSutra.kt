package dev.panini.ashtadhyayi.adhyaya5.pada4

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

/**
 * 5.4.70 किमः क्षेपे: after किम् in blame there is no समासान्त: किंराजा, किंसखा, किंगौः.
 */
object KimanhKsepeSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.70",
    text = "किमः क्षेपे",
    hindiExplanation = "निन्दा अर्थ वाले किम् के बाद समासान्त प्रत्यय नहीं होता (किंराजा, किंसखा)।",
    type = SutraType.NISHEDHA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540070,
    role = SutraRole.Nishedha,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext): Boolean {
        if (context.padas.size < 2) return false
        val first = context.padas.first().upadesha
        return first == "किम्" && SamasaSemanticRelation.CENSURE in context.semanticRelations
    }

    override fun apply(context: SamasaRuleContext): SamasaRuleResult = SamasaRuleResult.NotApplicable
}
