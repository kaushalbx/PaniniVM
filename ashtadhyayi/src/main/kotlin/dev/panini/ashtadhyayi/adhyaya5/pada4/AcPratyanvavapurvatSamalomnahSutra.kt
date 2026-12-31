package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 5.4.75 अच् प्रत्यन्ववपूर्वात् सामलोम्नः: सामन् and लोमन् after प्रति, अनु or अव take अच्. प्रतिसामम्, अनुलोमम्.
 *
 * Vārttikas: `KrshnodakpandupurvayaBhumehVartika`, `SankhyapurvayaBhumehVartika`.
 */
object AcPratyanvavapurvatSamalomnahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.75",
    text = "अच् प्रत्यन्ववपूर्वात् सामलोम्नः",
    hindiExplanation = "प्रति, अनु, अव के बाद सामन् और लोमन् से अच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540075,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("प्रति", "अनु", "अव") && context.uttaraPada.upadesha in setOf("सामन्", "लोमन्")

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1))
}
