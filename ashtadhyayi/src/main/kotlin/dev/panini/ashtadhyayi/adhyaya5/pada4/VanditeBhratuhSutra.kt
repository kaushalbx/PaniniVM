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

/** 5.4.157 वन्दिते भ्रातुः: कप् is denied after भ्रातृ when the brother is praised. सुभ्राता. */
object VanditeBhratuhSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.157",
    text = "वन्दिते भ्रातुः",
    hindiExplanation = "वन्दित भ्रातृ-अर्थ में कप् का निषेध होता है।",
    type = SutraType.NISHEDHA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540157,
    role = SutraRole.Niyama,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 80,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.uttaraPada.upadesha == "भ्रातृ" &&
        SamasaSemanticRelation.PRAISED_REFERENT in context.semanticRelations

    override fun apply(context: SamasaRuleContext) = SamasaRuleResult.NotApplicable
}
