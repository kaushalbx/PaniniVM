package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.core.SamasaType
import dev.panini.core.SamasantaAffix
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 5.4.154 शेषाद्विभाषा: a bahuvrīhi for which no other samāsānta is taught optionally takes कप्. बहुखट्वाकः /
 * बहुखट्वः.
 */
object SesadVibhasaCanonicalSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.154",
    text = "शेषाद्विभाषा",
    hindiExplanation = "जिस बहुव्रीहि से कोई समासान्त न कहा गया हो, उससे कप् विकल्प से होता है।",
    type = SutraType.VIBHASHA,
    chapter = 5,
    pada = 4,
    optional = true,
    kramaValue = 540154,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 5,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        SamasaSemanticRelation.RESIDUAL_KAP_OPTION in context.semanticRelations

    override fun apply(context: SamasaRuleContext) = formedWithAffix(context, SamasantaAffix.KAP)
}
