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

/** 6.3.44: नद्याः शेषस्यान्यतरस्याम्. */
object NadyahSesasyanyatarasyamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.44",
    text = "नद्याः शेषस्यान्यतरस्याम्",
    hindiExplanation = "शेष नदी-संज्ञक स्त्री का निर्दिष्ट उत्तरपदों से पहले विकल्प से ह्रस्व होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 3,
    optional = true,
    kramaValue = 630044,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 10,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        SamasaMorphologicalFeature.NADI in context.purvaPada.morphologicalFeatures &&
        SamasaMorphologicalFeature.KRIT_DERIVED !in context.purvaPada.morphologicalFeatures &&
        (SamasaMorphologicalFeature.FEMININE_NGI !in context.purvaPada.morphologicalFeatures || vowelCount(context) == 1) &&
        nadiFinal(context) &&
        context.uttaraPada.upadesha in ghaClass
    override fun apply(context: SamasaRuleContext) = shortenFeminine(context, "6.3.44")
}
