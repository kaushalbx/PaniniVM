package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.117: वनगिर्योः संज्ञायां कोटरकिंशुलकादीनाम्. */
object VanaGiryohSamjnayamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.117",
    text = "वनगिर्योः संज्ञायां कोटरकिंशुलकादीनाम्",
    hindiExplanation = "संज्ञा में निर्दिष्ट गणों के वन और गिरि से पहले दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630117,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 30,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        compoundContext(context) &&
        hasVowelFinal(context.purvaPada) &&
        SamasaSemanticRelation.PROPER_NAME in context.semanticRelations &&
        ((context.uttaraPada.upadesha == "वन" && SamasaMorphologicalFeature.KOTARADI in context.purvaPada.morphologicalFeatures) || (context.uttaraPada.upadesha == "गिरि" && SamasaMorphologicalFeature.KIMSULAKADI in context.purvaPada.morphologicalFeatures))
    override fun apply(context: SamasaRuleContext) = changedFirst(context, lengthenFinal(context.purvaPada), "6.3.117")
}
