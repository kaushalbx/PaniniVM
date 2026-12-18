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
 * 5.4.104 ब्रह्मणो जानपदाख्यायाम्: ब्रह्मन् takes टच् when the compound names a brahmin by country.
 * सुराष्ट्रब्रह्मः.
 */
object BrahmanoJanapadakhyayamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.104",
    text = "ब्रह्मणो जानपदाख्यायाम्",
    hindiExplanation = "जनपद के निवासी अर्थ में ब्रह्मन् से टच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540104,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.uttaraPada.upadesha == "ब्रह्मन्" &&
        SamasaSemanticRelation.COUNTRY_PERSON in context.semanticRelations

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1))
}
