package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 5.4.110 नदीपौर्णमास्याग्रहायणीभ्यः: नदी, पौर्णमासी and आग्रहायणी optionally take टच् in an avyayībhāva. उपनदम् /
 * उपनदि.
 */
object NadipaurnamasyagrahayanibhyahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.110",
    text = "नदीपौर्णमास्याग्रहायणीभ्यः",
    hindiExplanation = "अव्ययीभाव में नदी, पौर्णमासी, आग्रहायणी से टच् विकल्प से होता है।",
    type = SutraType.VIBHASHA,
    chapter = 5,
    pada = 4,
    optional = true,
    kramaValue = 540110,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.AVYAYIBHAVA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.uttaraPada.upadesha in setOf("नदी", "पौर्णमासी", "आग्रहायणी")

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1) + Svara.A)
}
