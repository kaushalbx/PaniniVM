package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.shiksha.Svara
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.43: घरूपकल्पचेलडब्रुवगोत्रमतहतेषु ङ्योऽनेकाचो ह्रस्वः. */
object GharupaKalpaCeladBruvaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.43",
    text = "घरूपकल्पचेलडब्रुवगोत्रमतहतेषु ङ्योऽनेकाचो ह्रस्वः",
    hindiExplanation = "निर्दिष्ट उत्तरपदों से पहले अनेकाच् ङी-अन्त स्त्री का अन्त्य स्वर ह्रस्व होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630043,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 20,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        SamasaMorphologicalFeature.FEMININE_NGI in context.purvaPada.morphologicalFeatures &&
        context.purvaPada.masculineCounterpart != null &&
        context.purvaPada.varnas.lastOrNull() == Svara.II &&
        vowelCount(context)>1 &&
        context.uttaraPada.upadesha in ghaClass
    override fun apply(context: SamasaRuleContext) = shortenFeminine(context, "6.3.43")
}
