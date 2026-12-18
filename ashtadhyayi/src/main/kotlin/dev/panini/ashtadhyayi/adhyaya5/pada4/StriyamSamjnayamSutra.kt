package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.core.Linga
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.143 स्त्रियां संज्ञायाम्: दन्त becomes दतृ in a feminine name. अयोदती. */
object StriyamSamjnayamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.143",
    text = "स्त्रियां संज्ञायाम्",
    hindiExplanation = "स्त्रीलिङ्ग संज्ञा में दन्त को दतृ आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540143,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 30,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.uttaraPada.upadesha == "दन्त" &&
        context.outputLinga == Linga.STRI &&
        SamasaSemanticRelation.PROPER_NAME in context.semanticRelations

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, listOf(Vyanjana.DA, Svara.A, Vyanjana.TA))
}
