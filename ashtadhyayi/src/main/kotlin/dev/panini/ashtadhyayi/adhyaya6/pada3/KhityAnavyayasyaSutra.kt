package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.66: खित्यनव्ययस्य. */
object KhityAnavyayasyaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.66",
    text = "खित्यनव्ययस्य",
    hindiExplanation = "खित्-व्युत्पन्न उत्तरपद से पहले अनव्यय पूर्वपद का अन्त्य स्वर ह्रस्व होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630066,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 10,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        SamasaMorphologicalFeature.KHIT_DERIVED in context.uttaraPada.morphologicalFeatures &&
        SamasaMorphologicalFeature.INDECLINABLE !in context.purvaPada.morphologicalFeatures &&
        (longIkFinal(context.purvaPada) || context.purvaPada.varnas.lastOrNull() == dev.panini.shiksha.Svara.AA)
    override fun apply(context: SamasaRuleContext): SamasaRuleResult { val first =
        shortFeminine(context.purvaPada); return SamasaRuleResult.Formed(firstAndRest(context, first), "6.3.66 shortens the final before a khit-derived uttarapada.", memberEdits = mapOf(0 to first)) }
}
