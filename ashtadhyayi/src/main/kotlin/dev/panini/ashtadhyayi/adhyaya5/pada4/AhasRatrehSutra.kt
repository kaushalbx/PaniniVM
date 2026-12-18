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
 * 5.4.87 अहस्सर्वैकदेशसंख्यातपुण्याच्च रात्रेः: रात्रि after अहन्, सर्व, a word for a part, संख्यात or पुण्य takes
 * अच्. अहोरात्रः, सर्वरात्रः, पूर्वरात्रः.
 */
object AhasRatrehSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.87",
    text = "अहस्सर्वैकदेशसंख्यातपुण्याच्च रात्रेः",
    hindiExplanation = "अहन्, सर्व, एकदेशवाची, संख्यात, पुण्य आदि के बाद रात्रि से अच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540087,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    private val first = setOf("अहन्", "सर्व", "पूर्व", "अपर", "संख्यात", "पुण्य")

    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in first &&
        context.uttaraPada.upadesha == "रात्रि"

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1) + Svara.A)
}
