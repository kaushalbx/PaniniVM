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

/** 5.4.159 नाडीतन्त्र्योः स्वाङ्गे: कप् is denied after नाडी and तन्त्री as parts of the body. बहुतन्त्रीर्ग्रीवा. */
object NaditantryohSvangeSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.159",
    text = "नाडीतन्त्र्योः स्वाङ्गे",
    hindiExplanation = "स्वाङ्गवाची नाडी और तन्त्री में कप् का निषेध होता है।",
    type = SutraType.NISHEDHA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540159,
    role = SutraRole.Niyama,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 80,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.uttaraPada.upadesha in setOf("नाडी", "तन्त्री") &&
        SamasaSemanticRelation.BODY_PART in context.semanticRelations

    override fun apply(context: SamasaRuleContext) = SamasaRuleResult.NotApplicable
}
