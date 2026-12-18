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

/** 5.4.98 उत्तरमृगपूर्वाच्च सक्थ्नः: सक्थि after उत्तर, मृग or पूर्व takes टच्. उत्तरसक्थम्, मृगसक्थम्, पूर्वसक्थम्. */
object UttaramrgapurvacCaSakthnahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.98",
    text = "उत्तरमृगपूर्वाच्च सक्थ्नः",
    hindiExplanation = "उत्तर, मृग, पूर्व के बाद सक्थि से टच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540098,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("उत्तर", "मृग", "पूर्व") &&
        context.uttaraPada.upadesha == "सक्थि"

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1) + Svara.A)
}
