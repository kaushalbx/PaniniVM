package dev.panini.ashtadhyayi.vartika.adhyaya5.pada4

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.adhyaya5.pada4.formedWithFinalMember
import dev.panini.core.SamasaType
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** Vārttika on 5.4.73: निस्त्रिंशः, a sword beyond thirty fingers; निश्चत्वारिंशानि. */
object NistrimshadyarthamDacVartika : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "vartika:5.4.73:nistrimshadyartham", text = "डच्प्रकरणे संख्यायास्तत्पुरुषस्योपसंख्यानं कर्तव्यं निस्त्रिंशाद्यर्थम्",
    hindiExplanation = "तत्पुरुष में निस् के बाद संख्या से डच् समासान्त होता है और टि का लोप होता है।",
    type = SutraType.NITYA, chapter = 5, pada = 4, optional = false, kramaValue = 540073,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA, samasaPriority = 60,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 && context.purvaPada.upadesha in setOf("निस्", "निर्") && context.uttaraPada.upadesha in setOf("त्रिंशत्", "चत्वारिंशत्")

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(2) + Svara.A)
}
