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

/** 5.4.114 अङ्गुलेर्दारुणि: a bahuvrīhi ending in अङ्गुलि takes षच् of a wooden thing. द्व्यङ्गुलं दारु. */
object AngulerDaruniSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.114",
    text = "अङ्गुलेर्दारुणि",
    hindiExplanation = "दारु (लकड़ी) अर्थ में अङ्गुलि-अन्त बहुव्रीहि से षच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540114,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.uttaraPada.upadesha == "अङ्गुलि" &&
        SamasaSemanticRelation.WOODEN_OBJECT in context.semanticRelations

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1) + Svara.A)
}
