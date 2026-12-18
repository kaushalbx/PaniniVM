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

/** 6.3.63: ङ्यापोः संज्ञाछन्दसोर्बहुलम् (compound portion). */
object NgyapohSamjnaChandasorBahulamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.63",
    text = "ङ्यापोः संज्ञाछन्दसोर्बहुलम्",
    hindiExplanation = "संज्ञा और छन्दस् में ङी तथा आप् का बहुलता से ह्रस्व होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 3,
    optional = true,
    kramaValue = 630063,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 30,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.morphologicalFeatures.any { it == SamasaMorphologicalFeature.FEMININE_NGI || it == SamasaMorphologicalFeature.FEMININE_AAP } &&
        context.semanticRelations.any { it == SamasaSemanticRelation.PROPER_NAME || it == SamasaSemanticRelation.VEDIC_REGISTER }
    override fun apply(context: SamasaRuleContext): SamasaRuleResult { val s =
        shortFeminine(context.purvaPada); return SamasaRuleResult.Formed(firstAndRest(context, s), "6.3.63 optionally shortens a feminine ending in its licensed register.", memberEdits = mapOf(0 to s)) }
}
