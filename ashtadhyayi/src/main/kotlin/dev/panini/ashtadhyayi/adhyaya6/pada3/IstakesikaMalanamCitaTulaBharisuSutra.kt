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

/** 6.3.65: इष्टकेषीकामालानां चिततूलभारिषु. */
object IstakesikaMalanamCitaTulaBharisuSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.65",
    text = "इष्टकेषीकामालानां चिततूलभारिषु",
    hindiExplanation = "इष्टका-चित, इषीका-तूल और माला-भारिन् में पूर्वपद का ह्रस्व होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630065,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 40,
), SamasaSutra, UniversalSamasaTransformation {
    private val pairs = mapOf("इष्टका" to "चित", "इषीका" to "तूल", "माला" to "भारिन्")
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        pairs[context.purvaPada.upadesha] == context.uttaraPada.upadesha
    override fun apply(context: SamasaRuleContext): SamasaRuleResult { val s =
        shortFeminine(context.purvaPada); return SamasaRuleResult.Formed(firstAndRest(context, s), "6.3.65 shortens the listed pūrvapada.", memberEdits = mapOf(0 to s)) }
}
