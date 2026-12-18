package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.149 पूर्णाद्विभाषा: the final of काकुद is optionally elided after पूर्ण. पूर्णकाकुत् / पूर्णकाकुदः. */
object PurnadVibhasaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.149",
    text = "पूर्णाद्विभाषा",
    hindiExplanation = "पूर्ण के बाद काकुद के अन्त्य का लोप विकल्प से होता है।",
    type = SutraType.VIBHASHA,
    chapter = 5,
    pada = 4,
    optional = true,
    kramaValue = 540149,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 50,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha == "पूर्ण" &&
        context.uttaraPada.upadesha == "काकुद"

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1))
}
