package dev.panini.ashtadhyayi.adhyaya6.pada3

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

/** 6.3.84: समानस्य छन्दस्यमूर्धप्रभृत्युदर्केषु. */
object SamanasyaChandasyAmurdhaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.84",
    text = "समानस्य छन्दस्यमूर्धप्रभृत्युदर्केषु",
    hindiExplanation = "छन्दस् में निर्दिष्ट अपवादों को छोड़कर समान के स्थान पर स होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630084,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 10,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha in setOf("समान", "समान्") &&
        SamasaSemanticRelation.VEDIC_REGISTER in context.semanticRelations &&
        context.uttaraPada.upadesha !in setOf("मूर्धन्", "प्रभृति", "उदर्क")
    override fun apply(context: SamasaRuleContext) = substitution(context, "स", "6.3.84")
}
