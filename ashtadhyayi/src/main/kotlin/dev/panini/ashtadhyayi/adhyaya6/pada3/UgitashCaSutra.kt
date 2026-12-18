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

/** 6.3.45: उगितश्च. */
object UgitashCaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.45",
    text = "उगितश्च",
    hindiExplanation = "उगित्-व्युत्पन्न नदी का निर्दिष्ट उत्तरपदों से पहले विकल्प से ह्रस्व होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 3,
    optional = true,
    kramaValue = 630045,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 30,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        SamasaMorphologicalFeature.UGIT_DERIVED in context.purvaPada.morphologicalFeatures &&
        SamasaMorphologicalFeature.NADI in context.purvaPada.morphologicalFeatures &&
        nadiFinal(context) &&
        context.uttaraPada.upadesha in ghaClass
    override fun apply(context: SamasaRuleContext) = shortenFeminine(context, "6.3.45")
}
