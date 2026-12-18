package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.58: पेषंवासवाहनधिषु च. */
object PesamVasaVahanaDhisuCaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.58",
    text = "पेषंवासवाहनधिषु च",
    hindiExplanation = "पेषम्, वास, वाहन और धि उत्तरपद होने पर उदक के स्थान पर उद् होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630058,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 20,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        hasFirst(context, "उदक") &&
        context.uttaraPada.upadesha in setOf("पेषम्", "पेषं", "वास", "वाहन", "धि")
    override fun apply(context: SamasaRuleContext) = replaceFirst(context, "उद्", "6.3.58")
}
