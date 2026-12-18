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

/** 6.3.116: नहिवृतिवृषिव्यधिरुचिसहितनिषु क्वौ. */
object NahiVrtiVrsiVyadhiSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.116",
    text = "नहिवृतिवृषिव्यधिरुचिसहितनिषु क्वौ",
    hindiExplanation = "क्वि-व्युत्पन्न पठित धातु-उत्तरपदों से पहले पूर्वपद का दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630116,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 20,
), SamasaSutra, UniversalSamasaTransformation {
    private val roots = setOf("नह्", "वृत्", "वृष्", "व्यध्", "रुच्", "सह्", "तन्")
    override fun matches(context: SamasaRuleContext) =
        compoundContext(context) &&
        hasVowelFinal(context.purvaPada) &&
        context.uttaraPada.upadesha in roots &&
        SamasaMorphologicalFeature.KVI_DERIVED in context.uttaraPada.morphologicalFeatures
    override fun apply(context: SamasaRuleContext) = changedFirst(context, lengthenFinal(context.purvaPada), "6.3.116")
}
