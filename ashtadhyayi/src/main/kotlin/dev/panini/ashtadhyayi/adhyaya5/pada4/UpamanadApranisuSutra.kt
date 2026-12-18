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

/** 5.4.97 उपमानादप्राणिषु: श्वन् as a comparison, of something not living, takes टच्. आकर्षश्वः. */
object UpamanadApranisuSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.97",
    text = "उपमानादप्राणिषु",
    hindiExplanation = "उपमान श्वन् से टच् समासान्त होता है, जब अर्थ प्राणी न हो।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540097,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.uttaraPada.upadesha == "श्वन्" &&
        SamasaSemanticRelation.NON_ANIMATE_REFERENT in context.semanticRelations

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1))
}
