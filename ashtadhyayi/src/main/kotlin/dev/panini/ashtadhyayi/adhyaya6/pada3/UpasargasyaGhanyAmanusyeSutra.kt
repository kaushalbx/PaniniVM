package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.shiksha.Samjna
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.122: उपसर्गस्य घञ्यमनुष्ये बहुलम्. */
object UpasargasyaGhanyAmanusyeSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.122",
    text = "उपसर्गस्य घञ्यमनुष्ये बहुलम्",
    hindiExplanation = "अमनुष्यवाची घञ् उत्तरपद से पहले उपसर्ग का बहुलता से दीर्घ होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 3,
    optional = true,
    kramaValue = 630122,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 20,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        compoundContext(context) &&
        hasVowelFinal(context.purvaPada) &&
        Samjna.UPASARGA in context.purvaPada.samjnas &&
        SamasaMorphologicalFeature.GHAN_DERIVED in context.uttaraPada.morphologicalFeatures &&
        SamasaSemanticRelation.NON_ANIMATE_REFERENT in context.semanticRelations
    override fun apply(context: SamasaRuleContext) = changedFirst(context, lengthenFinal(context.purvaPada), "6.3.122")
}
