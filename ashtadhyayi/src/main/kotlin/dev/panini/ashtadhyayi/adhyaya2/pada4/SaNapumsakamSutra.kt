package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.sutra.*

/**
 * 2.4.17 स नपुंसकम्: a द्विगु that means a group is neuter: पञ्चगवम्. By the vārttikas on it one whose second member ends in अ is feminine (त्रिलोकी, पञ्चपूली),
 * but not one in पात्र and the like (पञ्चपात्रम्, चतुर्युगम्, त्रिभुवनम्). The other vārttikas (पञ्चखट्वी, पञ्चतक्षी) are options and are not given.
 */
object SaNapumsakamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "2.4.17",
    text = "स नपुंसकम्",
    hindiExplanation = "समाहार अर्थ का द्विगु नपुंसक होता है।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240017,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.DVIGU,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.samasaType == SamasaType.DVIGU

    /** अकारान्तोत्तरपदो द्विगुः स्त्रियां भाष्यते; पात्रादिभ्यः प्रतिषेधः. */
    fun isFeminine(context: SamasaRuleContext) = matches(context) && context.padas.last().varnas.lastOrNull() == Svara.A &&
        context.padas.last().upadesha !in setOf("पात्र", "युग", "भुवन", "पथ", "रात्र", "अह")

    override fun apply(context: SamasaRuleContext) = SamasaRuleResult.Formed(context.padas.joinToString("") { it.upadesha }, "2.4.17: a द्विगु of a group is neuter, or feminine when its second member ends in अ.")
}
