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

/** 6.3.50: हृदयस्य हृल्लेखयदणलासेषु (compound-member portion: लेख, लास). */
object HrdayasyaHrllekhayadanalasesuSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.50",
    text = "हृदयस्य हृल्लेखयदणलासेषु",
    hindiExplanation = "लेख और लास उत्तरपद होने पर हृदय के स्थान पर हृद् होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630050,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 20,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        hasFirst(context, "हृदय") &&
        context.uttaraPada.upadesha in setOf("लेख", "लास")
    override fun apply(context: SamasaRuleContext) = replaceFirst(context, "हृद्", "6.3.50")
}
