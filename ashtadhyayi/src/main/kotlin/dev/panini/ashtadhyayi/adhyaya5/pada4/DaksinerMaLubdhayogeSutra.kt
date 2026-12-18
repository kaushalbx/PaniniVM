package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.core.SamasaType
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.126 दक्षिणेर्मा लुब्धयोगे: दक्षिणेर्मन् is given ready-made in connection with a hunter. दक्षिणेर्मा मृगः. */
object DaksinerMaLubdhayogeSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.126",
    text = "दक्षिणेर्मा लुब्धयोगे",
    hindiExplanation = "लुब्ध (व्याध) के सम्बन्ध में दक्षिणेर्मन् निपातित है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540126,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size == 2 &&
        context.purvaPada.upadesha in setOf("दक्षिण", "दक्षिणा") &&
        context.uttaraPada.upadesha == "ईर्म" &&
        SamasaSemanticRelation.HUNTER_ASSOCIATION in context.semanticRelations

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas + Vyanjana.NA)
}
