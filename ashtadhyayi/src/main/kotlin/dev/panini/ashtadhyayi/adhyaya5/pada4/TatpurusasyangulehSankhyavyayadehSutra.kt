package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 5.4.86 तत्पुरुषस्याङ्गुलेः संख्याऽव्ययादेः: अङ्गुलि ending a tatpuruṣa that begins with a numeral or an avyaya
 * takes अच्. द्व्यङ्गुलम्, निरङ्गुलम्.
 */
object TatpurusasyangulehSankhyavyayadehSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.86",
    text = "तत्पुरुषस्याङ्गुलेः संख्याऽव्ययादेः",
    hindiExplanation = "संख्या या अव्यय पूर्वपद वाले तत्पुरुष में अङ्गुलि से अच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540086,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    private val numerals = setOf("द्वि", "त्रि", "चतुर्", "पञ्च", "षट्", "सप्त", "अष्ट", "नव", "दश")

    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 && context.uttaraPada.upadesha == "अङ्गुलि" &&
        (context.purvaPada.upadesha in numerals || Samjna.AVYAYA in context.purvaPada.samjnas)

    override fun apply(context: SamasaRuleContext): SamasaRuleResult {
        return formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1) + Svara.A)
    }
}
